package com.wkclz.sql2api.manager.domain.entity;

import com.wkclz.common.annotation.Desc;
import com.wkclz.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;




/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_param (API 参数) 重新生成代码会覆盖
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class ApiDefinitionParam extends BaseEntity {

    /**
     * API 编码
     */
    @Desc("API 编码")
    private String apiCode;

    /**
     * 字段名称
     */
    @Desc("字段名称")
    private String fieldName;

    /**
     * 字段表单类型
     */
    @Desc("字段表单类型")
    private String fieldFormType;

    /**
     * Placeholder
     */
    @Desc("Placeholder")
    private String placeholder;

    /**
     * 必填
     */
    @Desc("必填")
    private Integer required;

    /**
     * 校验字典项
     */
    @Desc("校验字典项")
    private String dictType;


    public static ApiDefinitionParam copy(ApiDefinitionParam source, ApiDefinitionParam target) {
        if (target == null ) { target = new ApiDefinitionParam();}
        if (source == null) { return target; }
        target.setId(source.getId());
        target.setApiCode(source.getApiCode());
        target.setFieldName(source.getFieldName());
        target.setFieldFormType(source.getFieldFormType());
        target.setPlaceholder(source.getPlaceholder());
        target.setRequired(source.getRequired());
        target.setDictType(source.getDictType());
        target.setSort(source.getSort());
        target.setCreateTime(source.getCreateTime());
        target.setCreateBy(source.getCreateBy());
        target.setUpdateTime(source.getUpdateTime());
        target.setUpdateBy(source.getUpdateBy());
        target.setRemark(source.getRemark());
        target.setVersion(source.getVersion());
        return target;
    }

    public static ApiDefinitionParam copyIfNotNull(ApiDefinitionParam source, ApiDefinitionParam target) {
        if (target == null ) { target = new ApiDefinitionParam();}
        if (source == null) { return target; }
        if (source.getId() != null) { target.setId(source.getId()); }
        if (source.getApiCode() != null) { target.setApiCode(source.getApiCode()); }
        if (source.getFieldName() != null) { target.setFieldName(source.getFieldName()); }
        if (source.getFieldFormType() != null) { target.setFieldFormType(source.getFieldFormType()); }
        if (source.getPlaceholder() != null) { target.setPlaceholder(source.getPlaceholder()); }
        if (source.getRequired() != null) { target.setRequired(source.getRequired()); }
        if (source.getDictType() != null) { target.setDictType(source.getDictType()); }
        if (source.getSort() != null) { target.setSort(source.getSort()); }
        if (source.getCreateTime() != null) { target.setCreateTime(source.getCreateTime()); }
        if (source.getCreateBy() != null) { target.setCreateBy(source.getCreateBy()); }
        if (source.getUpdateTime() != null) { target.setUpdateTime(source.getUpdateTime()); }
        if (source.getUpdateBy() != null) { target.setUpdateBy(source.getUpdateBy()); }
        if (source.getRemark() != null) { target.setRemark(source.getRemark()); }
        if (source.getVersion() != null) { target.setVersion(source.getVersion()); }
        return target;
    }

}

