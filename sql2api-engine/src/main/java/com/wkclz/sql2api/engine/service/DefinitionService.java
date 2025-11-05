package com.wkclz.sql2api.engine.service;//package com.wkclz.sys.service;

import cn.hutool.core.date.DateUtil;
import com.wkclz.common.exception.BizException;
import com.wkclz.common.utils.MapUtil;
import com.wkclz.mybatis.helper.MyBatisHelper;
import com.wkclz.spring.helper.ResponseHelper;
import com.wkclz.sql2api.engine.dao.CustomApiDefinitionResultMapper;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinition;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionResult;
import com.wkclz.sql2api.engine.helper.ExcelHelper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DefinitionService {

    @Resource
    private CustomApiDefinitionResultMapper customApiDefinitionResultMapper;

    public void definitionExport(HttpServletResponse response, ApiDefinition report, Map<String, Object> map) {
        if (report == null) {
            throw BizException.error("report 不能为空");
        }
        String resultType = report.getResultType();
        String dataScript = report.getApiScript();
        String apiCode = report.getApiCode();
        if (StringUtils.isBlank(resultType)) {
            throw BizException.error("resultType 不能为空");
        }
        if (StringUtils.isBlank(dataScript)) {
            throw BizException.error("dataScript 不能为空");
        }

        Integer autocamel = report.getApiScriptAutocamel();
        boolean toCamel = autocamel != null && autocamel == 1;

        List<LinkedHashMap> data = new ArrayList<>();
        if ("OBJECT".equals(resultType)) {
            if (toCamel) {
                data = MyBatisHelper.selectListToCamel(dataScript, map);
            } else {
                data = MyBatisHelper.selectList(dataScript, map);
            }
            // 查询对象也使用 List。再取第一个结果做列表转换处理
            if (data.size() > 1) {
                data = MapUtil.linkedHashMap2List(data.get(0));
            }
        }
        if ("LIST".equals(resultType) || "PAGE".equals(resultType)) {
            if (toCamel) {
                data = MyBatisHelper.selectListToCamel(dataScript, map);
            } else {
                data = MyBatisHelper.selectList(dataScript, map);
            }
        }

        String name = report.getApiName() + "_" + DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss");

        List<ApiDefinitionResult> results = customApiDefinitionResultMapper.getApiDefinitionResults(apiCode);
        List<String> dataKeys = results.stream().map(ApiDefinitionResult::getFieldCode).toList();
        List<String> headers = results.stream().map(ApiDefinitionResult::getFieldName).toList();
        String file = ExcelHelper.createFile(name, data, dataKeys, headers);
        ResponseHelper.resopnseExcel(response, file);
    }



}
