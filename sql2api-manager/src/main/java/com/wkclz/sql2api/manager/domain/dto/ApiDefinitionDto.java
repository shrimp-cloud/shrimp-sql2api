package com.wkclz.sql2api.manager.domain.dto;

import com.wkclz.sql2api.manager.domain.entity.ApiDefinition;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinitionParam;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinitionResult;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition (API 定义) 数据库实例扩展，代码重新生成不覆盖
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class ApiDefinitionDto extends ApiDefinition {


    private String groupName;



    private Integer paramCount;

    private Integer resultCount;

    private List<ApiDefinitionParam> params;

    private List<ApiDefinitionResult> results;




    /**
     * entity 转 Dto
     * @param source
     * @return
     */
    public static ApiDefinitionDto copy(ApiDefinition source) {
        ApiDefinitionDto target = new ApiDefinitionDto();
        ApiDefinition.copy(source, target);
        return target;
    }
}

