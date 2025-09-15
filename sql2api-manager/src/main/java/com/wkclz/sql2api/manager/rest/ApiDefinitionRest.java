package com.wkclz.sql2api.manager.rest;

import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.entity.Result;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.mybatis.base.PageData;
import com.wkclz.sql2api.manager.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinition;
import com.wkclz.sql2api.manager.service.ApiDefinitionService;
import jakarta.annotation.Resource;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

/**
 * @author shrimp
 */
@RestController
@RequestMapping("${sql2api.rest-prefix:/sql2api}")
public class ApiDefinitionRest {


    @Resource
    private ApiDefinitionService apiDefinitionService;

    @GetMapping(Routes.DEFINITION_PAGE)
    public Result definitionPage(ApiDefinitionDto dto) {
        PageData<ApiDefinitionDto> page = apiDefinitionService.definitionPage(dto);
        return Result.data(page);
    }

    @GetMapping(Routes.DEFINITION_DETAIL)
    public Result definitionDetail(ApiDefinition entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        ApiDefinition ag = apiDefinitionService.get(entity.getId());
        return Result.data(ag);
    }
    @PostMapping(Routes.DEFINITION_CREATE)
    public Result definitionCreate(@RequestBody ApiDefinition entity) {
        paramCheck(entity);
        ApiDefinition ag = apiDefinitionService.create(entity);
        return Result.data(ag);
    }
    @PostMapping(Routes.DEFINITION_UPDATE)
    public Result definitionUpdate(@RequestBody ApiDefinition entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        AssertUtil.notNull(entity.getVersion(), ResultStatus.UPDATE_NO_VERSION.getMsg());
        paramCheck(entity);
        ApiDefinition ag = apiDefinitionService.update(entity);
        return Result.data(ag);
    }
    @PostMapping(Routes.DEFINITION_DELETE)
    public Result definitionDelete(@RequestBody ApiDefinition entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        Integer d = apiDefinitionService.delete(entity);
        return Result.data(d);
    }

    private static void paramCheck(ApiDefinition entity) {
        Assert.notNull(entity.getGroupCode(), "groupCode can not be null");
        Assert.notNull(entity.getApiName(), "apiName can not be null");
        Assert.notNull(entity.getApiMethod(), "apiMethod can not be null");
        Assert.notNull(entity.getApiName(), "apiName can not be null");
        Assert.notNull(entity.getApiUri(), "apiUri can not be null");
        Assert.notNull(entity.getResultType(), "resultType can not be null");
        if (entity.getEnableFlag() == null) {
            entity.setEnableFlag(1);
        }
        if (entity.getHumpConversionSwitch() == null) {
            entity.setHumpConversionSwitch(1);
        }
    }

}
