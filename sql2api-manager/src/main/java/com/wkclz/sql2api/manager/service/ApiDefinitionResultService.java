package com.wkclz.sql2api.manager.service;

import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.exception.BizException;
import com.wkclz.common.exception.UserException;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.common.utils.StringUtil;
import com.wkclz.mybatis.base.BaseService;
import com.wkclz.mybatis.bean.ColumnQuery;
import com.wkclz.mybatis.bean.DataTypeEnum;
import com.wkclz.mybatis.helper.MyBatisHelper;
import com.wkclz.mybatis.service.TableInfoService;
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionResultDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionResult;
import com.wkclz.sql2api.manager.dao.ApiDefinitionResultMapper;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.EnumUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_result (接口结果) 单表服务类，代码重新生成不覆盖. 只建议完成单表的逻辑，或主表为 api_definition_result 的逻辑. 其他逻辑放 custom 中
 */
 
@Service
public class ApiDefinitionResultService extends BaseService<ApiDefinitionResult, ApiDefinitionResultMapper> {


    @Resource
    private TableInfoService tableInfoService;


    public List<ApiDefinitionResult> definitionResultList(ApiDefinitionResult entity) {
        return mapper.getDefinitionResultList(entity);
    }

    public ApiDefinitionResult create(ApiDefinitionResult entity) {
        duplicateCheck(entity);
        mapper.insert(entity);
        return entity;
    }

    public ApiDefinitionResult update(ApiDefinitionResult entity) {
        duplicateCheck(entity);
        AssertUtil.notNull(entity.getId(), "请求错误！参数[id]不能为空");
        AssertUtil.notNull(entity.getVersion(), "请求错误！参数[version]不能为空");
        ApiDefinitionResult oldEntity = get(entity.getId());
        if (oldEntity == null) {
            throw BizException.error(ResultStatus.RECORD_NOT_EXIST);
        }
        ApiDefinitionResult.copyIfNotNull(entity, oldEntity);
        updateSelective(oldEntity);
        return oldEntity;
    }



    public List<ApiDefinitionResult> getResultsByReportCode(String apiCode) {
        if (StringUtils.isBlank(apiCode)) {
            return Collections.emptyList();
        }
        ApiDefinitionResult p = new ApiDefinitionResult();
        p.setApiCode(apiCode);
        p.setOrderBy("sort ASC, id ASC");
        return list(p);
    }



    public List<ApiDefinitionResult> resultsExtract(ApiDefinitionResultDto dto, Map<String, Object> map) {
        // 查询原有的
        ApiDefinitionResult p = new ApiDefinitionResult();
        p.setApiCode(dto.getApiCode());
        p.setOrderBy("sort ASC, id ASC");
        List<ApiDefinitionResult> list = list(p);
        String sql = dto.getApiScript();

        List<String> fieldSet = list.stream().map(ApiDefinitionResult::getFieldCode).toList();

        // 从 sql 内提取
        List<String> results = MyBatisHelper.sql2Results(sql, map);

        // 从字段名获取
        List<ColumnQuery> columnInfos = null;
        if (CollectionUtils.isNotEmpty(results)) {
            ColumnQuery ci = new ColumnQuery();
            ci.setColumnNames(results);
            columnInfos = tableInfoService.getColumnInfos4Options(ci);
        }

        for (String result : results) {
            if (dto.getApiScriptAutocamel() != null && dto.getApiScriptAutocamel() == 1) {
                result = StringUtil.underlineToCamel(result);
            }
            if (fieldSet.contains(result)) {
                continue;
            }
            ApiDefinitionResult rp = new ApiDefinitionResult();
            list.add(rp);
            rp.setApiCode(dto.getApiCode());
            rp.setFieldCode(result);

            rp.setFieldType("String");
            rp.setFieldName(result);

            if (columnInfos != null) {
                for (ColumnQuery columnInfo : columnInfos) {
                    String columnName = columnInfo.getColumnName();
                    if (dto.getApiScriptAutocamel() != null && dto.getApiScriptAutocamel() == 1) {
                        columnName = StringUtil.underlineToCamel(columnName);
                    }
                    if (result.equalsIgnoreCase(columnName)) {
                        rp.setFieldName(columnInfo.getColumnComment());
                        String dataType = columnInfo.getDataType().toUpperCase();
                        if (EnumUtils.isValidEnum(DataTypeEnum.class, dataType)) {
                            DataTypeEnum e = DataTypeEnum.valueOf(dataType);
                            rp.setFieldType(e.getTsType());
                            rp.setFieldFormType(e.getInputType());
                        }
                        break;
                    }
                }
            }
        }

        Integer maxSort = 0;
        for (ApiDefinitionResult result : list) {
            if (result.getSort() != null && result.getSort() > maxSort) {
                maxSort = result.getSort();
            }
        }
        for (ApiDefinitionResult result : list) {
            if (result.getSort() == null) {
                result.setSort(++maxSort);
            }
            if (result.getWidth() == null) {
                result.setWidth(120);
            }
            if (StringUtils.isBlank(result.getRemark())) {
                result.setRemark(result.getFieldName());
            }
        }
        return list;
    }



    private void duplicateCheck(ApiDefinitionResult entity) {
        AssertUtil.notNull(entity);
        // 唯一条件为空，直接通过
        if (true) {
            return;
        }
        
        // 唯一条件不为空，请设置唯一条件
        ApiDefinitionResult param = new ApiDefinitionResult();
        // 唯一条件
        param = get(param);
        if (param == null) {
            return;
        }
        if (param.getId().equals(entity.getId())) {
            return;
        }
        // 查到有值，为新增或 id 不一样场景，为数据重复
        throw UserException.error(ResultStatus.RECORD_DUPLICATE);
    }

}
