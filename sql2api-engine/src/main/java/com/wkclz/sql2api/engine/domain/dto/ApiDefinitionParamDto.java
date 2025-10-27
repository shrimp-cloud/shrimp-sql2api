package com.wkclz.sql2api.engine.domain.dto;

import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_param (API 参数) 数据库实例扩展，代码重新生成不覆盖
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class ApiDefinitionParamDto extends ApiDefinitionParam {


    private String apiScript;
    private Integer apiScriptAutocamel;



    /**
     * entity 转 Dto
     * @param source
     * @return
     */
    public static ApiDefinitionParamDto copy(ApiDefinitionParam source) {
        ApiDefinitionParamDto target = new ApiDefinitionParamDto();
        ApiDefinitionParam.copy(source, target);
        return target;
    }
}

