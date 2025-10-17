package com.wkclz.sql2api.manager.domain.dto;

import com.wkclz.sql2api.manager.domain.entity.ApiDefinition;
import lombok.Data;

/**
 * @author shrimp
 */
@Data
public class ApiDefinitionDto extends ApiDefinition {

    private String groupName;

}
