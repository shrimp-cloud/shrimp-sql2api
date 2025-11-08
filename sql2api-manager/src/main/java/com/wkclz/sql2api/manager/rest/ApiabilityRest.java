package com.wkclz.sql2api.manager.rest;


import com.wkclz.common.entity.Result;
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinition;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionParam;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionResult;
import com.wkclz.sql2api.engine.service.CustomApiDefinitionParamService;
import com.wkclz.sql2api.engine.service.CustomApiDefinitionResultService;
import com.wkclz.sql2api.engine.service.CustomApiDefinitionService;
import com.wkclz.sql2api.engine.service.DefinitionService;
import com.wkclz.sql2api.manager.service.ApiDefinitionService;
import lombok.AllArgsConstructor;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * @author shrimp
 */
@AllArgsConstructor
@RestController
@RequestMapping("${sql2api.rest-prefix:/sql2api}")
public class ApiabilityRest {

    private final ApiDefinitionService apiDefinitionService;
    private final DefinitionService definitionService;
    private final CustomApiDefinitionService customApiDefinitionService;
    private final CustomApiDefinitionParamService customApiDefinitionParamService;
    private final CustomApiDefinitionResultService customApiDefinitionResultService;

    @GetMapping(Routes.APIABILITY_API_OPTIONS)
    public Result apiabilityApiAptions() {
        List<ApiDefinition> options = apiDefinitionService.getApiOptions();
        return Result.data(options);
    }

    @GetMapping(Routes.APIABILITY_API_DETAIL)
    public Result apiabilityApiDetail(String apiCode) {
        Assert.notNull(apiCode, "apiCode 不能为空!");
        ApiDefinitionDto dto = customApiDefinitionService.getBriefByApiCode(apiCode);
        List<ApiDefinitionParam> params = customApiDefinitionParamService.getDefinitionParams(apiCode);
        List<ApiDefinitionResult> results = customApiDefinitionResultService.getApiDefinitionResults(apiCode);
        dto.setParams(params);
        dto.setResults(results);

        return Result.data(dto);
    }

}
