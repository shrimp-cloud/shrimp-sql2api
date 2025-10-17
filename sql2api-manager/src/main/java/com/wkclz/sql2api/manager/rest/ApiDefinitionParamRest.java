package com.wkclz.sql2api.manager.rest;

import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.entity.Result;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.sql2api.manager.domain.dto.ApiDefinitionParamDto;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinitionParam;
import com.wkclz.sql2api.manager.service.ApiDefinitionParamService;
import jakarta.annotation.Resource;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author shrimp
 */
@RestController
@RequestMapping("${sql2api.rest-prefix:/sql2api}")
public class ApiDefinitionParamRest {


    @Resource
    private ApiDefinitionParamService apiDefinitionParamService;

    @GetMapping(Routes.DEFINITION_PARAM_LIST)
    public Result definitionParamList(ApiDefinitionParamDto dto) {
        List<ApiDefinitionParam> list = apiDefinitionParamService.definitionParamList(dto);
        return Result.data(list);
    }

    @PostMapping(Routes.DEFINITION_PARAM_CREATE)
    public Result definitionParamCreate(@RequestBody ApiDefinitionParam entity) {
        paramCheck(entity);
        ApiDefinitionParam ag = apiDefinitionParamService.create(entity);
        return Result.data(ag);
    }
    @PostMapping(Routes.DEFINITION_PARAM_UPDATE)
    public Result definitionParamUpdate(@RequestBody ApiDefinitionParam entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        AssertUtil.notNull(entity.getVersion(), ResultStatus.UPDATE_NO_VERSION.getMsg());
        paramCheck(entity);
        ApiDefinitionParam ag = apiDefinitionParamService.update(entity);
        return Result.data(ag);
    }
    @PostMapping(Routes.DEFINITION_PARAM_REMOVE)
    public Result definitionParamRemove(@RequestBody ApiDefinitionParam entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        Integer d = apiDefinitionParamService.delete(entity);
        return Result.data(d);
    }

    private static void paramCheck(ApiDefinitionParam entity) {
        Assert.notNull(entity.getApiCode(), "apiCode can not be null");
        Assert.notNull(entity.getFieldName(), "fieldName can not be null");
        if (entity.getRequired() == null) {
            entity.setRequired(0);
        }
    }

}
