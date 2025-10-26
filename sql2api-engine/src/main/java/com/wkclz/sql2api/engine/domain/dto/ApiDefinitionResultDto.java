package com.wkclz.sql2api.engine.domain.dto;

import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionResult;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_result (接口结果) 数据库实例扩展，代码重新生成不覆盖
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class ApiDefinitionResultDto extends ApiDefinitionResult {


    private String apiScript;
    private Integer apiScriptAutocamel;



    /**
     * entity 转 Dto
     * @param source
     * @return
     */
    public static ApiDefinitionResultDto copy(ApiDefinitionResult source) {
        ApiDefinitionResultDto target = new ApiDefinitionResultDto();
        ApiDefinitionResult.copy(source, target);
        return target;
    }
}

