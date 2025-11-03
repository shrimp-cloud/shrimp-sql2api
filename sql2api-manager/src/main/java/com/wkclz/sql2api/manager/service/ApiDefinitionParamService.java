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
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionParamDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionParam;
import com.wkclz.sql2api.manager.dao.ApiDefinitionParamMapper;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.EnumUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_param (API 参数) 单表服务类，代码重新生成不覆盖. 只建议完成单表的逻辑，或主表为 api_definition_param 的逻辑. 其他逻辑放 custom 中
 */
 
@Service
public class ApiDefinitionParamService extends BaseService<ApiDefinitionParam, ApiDefinitionParamMapper> {

    @Resource
    private TableInfoService tableInfoService;

    public List<ApiDefinitionParam> definitionParamList(ApiDefinitionParam entity) {
        return mapper.getDefinitionParamList(entity);
    }

    public ApiDefinitionParam create(ApiDefinitionParam entity) {
        duplicateCheck(entity);
        mapper.insert(entity);
        return entity;
    }

    public ApiDefinitionParam update(ApiDefinitionParam entity) {
        duplicateCheck(entity);
        AssertUtil.notNull(entity.getId(), "请求错误！参数[id]不能为空");
        AssertUtil.notNull(entity.getVersion(), "请求错误！参数[version]不能为空");
        ApiDefinitionParam oldEntity = get(entity.getId());
        if (oldEntity == null) {
            throw BizException.error(ResultStatus.RECORD_NOT_EXIST);
        }
        ApiDefinitionParam.copyIfNotNull(entity, oldEntity);
        updateSelective(oldEntity);
        return oldEntity;
    }


    public List<ApiDefinitionParam> paramsExtract(ApiDefinitionParamDto dto) {
        // 查询原有的
        ApiDefinitionParam p = new ApiDefinitionParam();
        p.setApiCode(dto.getApiCode());
        p.setOrderBy("sort ASC, id ASC");
        List<ApiDefinitionParam> list = list(p);

        List<String> fieldSet = list.stream().map(ApiDefinitionParam::getFieldCode).toList();

        // 从 sql 内提取
        List<String> params = MyBatisHelper.sql2Params(dto.getApiScript());

        // 从表名获取
        List<ColumnQuery> columnInfos = null;
        if (CollectionUtils.isNotEmpty(params)) {
            List<String> columnNames = params.stream().map(StringUtil::camelToUnderline).toList();
            ColumnQuery ci = new ColumnQuery();
            ci.setColumnNames(columnNames);
            columnInfos = tableInfoService.getColumnInfos4Options(ci);
        }

        for (String param : params) {
            if (fieldSet.contains(param)) {
                continue;
            }
            ApiDefinitionParam rp = new ApiDefinitionParam();
            list.add(rp);
            rp.setApiCode(dto.getApiCode());
            rp.setFieldCode(param);

            rp.setFieldType("String");
            rp.setFieldName(param);
            rp.setPlaceholder(param);

            if (columnInfos != null) {
                for (ColumnQuery columnInfo : columnInfos) {
                    String columnName = columnInfo.getColumnName();
                    if (dto.getApiScriptAutocamel() != null && dto.getApiScriptAutocamel() == 1) {
                        columnName = StringUtil.underlineToCamel(columnName);
                    }
                    if (param.equalsIgnoreCase(columnName)) {
                        rp.setFieldName(columnInfo.getColumnComment());
                        rp.setPlaceholder(columnInfo.getColumnComment());
                        String dataType = columnInfo.getDataType().toUpperCase();
                        if (EnumUtils.isValidEnum(DataTypeEnum.class, dataType)) {
                            DataTypeEnum e = DataTypeEnum.valueOf(dataType);
                            rp.setFieldFormType(e.getInputType());
                            rp.setFieldType(e.getTsType());
                        }
                        break;
                    }
                }
            }
        }

        Integer maxSort = 0;
        for (ApiDefinitionParam param : list) {
            if (param.getSort() != null && param.getSort() > maxSort) {
                maxSort = param.getSort();
            }
        }
        for (ApiDefinitionParam param : list) {
            if (param.getSort() == null) {
                param.setSort(++maxSort);
            }
            if (param.getWidth() == null) {
                param.setWidth(120);
            }
            if (StringUtils.isBlank(param.getRemark())) {
                param.setRemark(param.getFieldName());
            }
        }
        return list;
    }




    private void duplicateCheck(ApiDefinitionParam entity) {
        AssertUtil.notNull(entity);
        // 唯一条件为空，直接通过
        if (true) {
            return;
        }
        
        // 唯一条件不为空，请设置唯一条件
        ApiDefinitionParam param = new ApiDefinitionParam();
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
