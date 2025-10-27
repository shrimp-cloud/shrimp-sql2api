package com.wkclz.sql2api.engine.domain.entity;

import com.wkclz.common.annotation.Desc;
import com.wkclz.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;




/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_result (接口结果) 重新生成代码会覆盖
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class ApiDefinitionResult extends BaseEntity {

    /**
     * 接口编码
     */
    @Desc("接口编码")
    private String apiCode;

    /**
     * 字段编码
     */
    @Desc("字段编码")
    private String fieldCode;

    /**
     * 字段名称
     */
    @Desc("字段名称")
    private String fieldName;

    /**
     * 字段类型
     */
    @Desc("字段类型")
    private String fieldType;

    /**
     * 字段表单类型
     */
    @Desc("字段表单类型")
    private String fieldFormType;

    /**
     * 宽度
     */
    @Desc("宽度")
    private Integer width;


    public static ApiDefinitionResult copy(ApiDefinitionResult source, ApiDefinitionResult target) {
        if (target == null ) { target = new ApiDefinitionResult();}
        if (source == null) { return target; }
        target.setId(source.getId());
        target.setApiCode(source.getApiCode());
        target.setFieldCode(source.getFieldCode());
        target.setFieldName(source.getFieldName());
        target.setFieldType(source.getFieldType());
        target.setFieldFormType(source.getFieldFormType());
        target.setWidth(source.getWidth());
        target.setSort(source.getSort());
        target.setCreateTime(source.getCreateTime());
        target.setCreateBy(source.getCreateBy());
        target.setUpdateTime(source.getUpdateTime());
        target.setUpdateBy(source.getUpdateBy());
        target.setRemark(source.getRemark());
        target.setVersion(source.getVersion());
        return target;
    }

    public static ApiDefinitionResult copyIfNotNull(ApiDefinitionResult source, ApiDefinitionResult target) {
        if (target == null ) { target = new ApiDefinitionResult();}
        if (source == null) { return target; }
        if (source.getId() != null) { target.setId(source.getId()); }
        if (source.getApiCode() != null) { target.setApiCode(source.getApiCode()); }
        if (source.getFieldCode() != null) { target.setFieldCode(source.getFieldCode()); }
        if (source.getFieldName() != null) { target.setFieldName(source.getFieldName()); }
        if (source.getFieldType() != null) { target.setFieldType(source.getFieldType()); }
        if (source.getFieldFormType() != null) { target.setFieldFormType(source.getFieldFormType()); }
        if (source.getWidth() != null) { target.setWidth(source.getWidth()); }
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

