package com.wkclz.sql2api.manager.rest;

import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.entity.Result;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.mybatis.bean.PageData;
import com.wkclz.sql2api.manager.domain.dto.ApiGroupDto;
import com.wkclz.sql2api.manager.domain.entity.ApiGroup;
import com.wkclz.sql2api.manager.service.ApiGroupService;
import jakarta.annotation.Resource;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author shrimp
 */
@RestController
@RequestMapping("${sql2api.rest-prefix:/sql2api}")
public class ApiGroupRest {


    @Resource
    private ApiGroupService apiGroupService;

    @GetMapping(Routes.GROUP_PAGE)
    public Result groupPage(ApiGroupDto dto) {
        PageData<ApiGroupDto> page = apiGroupService.groupPage(dto);
        return Result.data(page);
    }

    @GetMapping(Routes.GROUP_DETAIL)
    public Result groupDetail(ApiGroup entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        ApiGroup ag = apiGroupService.get(entity.getId());
        return Result.data(ag);
    }
    @PostMapping(Routes.GROUP_CREATE)
    public Result groupCreate(@RequestBody ApiGroup entity) {
        paramCheck(entity);
        ApiGroup ag = apiGroupService.create(entity);
        return Result.data(ag);
    }
    @PostMapping(Routes.GROUP_UPDATE)
    public Result groupUpdate(@RequestBody ApiGroup entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        AssertUtil.notNull(entity.getVersion(), ResultStatus.UPDATE_NO_VERSION.getMsg());
        paramCheck(entity);
        ApiGroup ag = apiGroupService.update(entity);
        return Result.data(ag);
    }
    @PostMapping(Routes.GROUP_REMOVE)
    public Result groupRemove(@RequestBody ApiGroup entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        Integer d = apiGroupService.delete(entity);
        return Result.data(d);
    }

    @GetMapping(Routes.GROUP_OPTIONS)
    public Result groupOptions() {
        List<ApiGroup> options = apiGroupService.getOptions();
        return Result.data(options);
    }



    private static void paramCheck(ApiGroup entity) {
        Assert.notNull(entity.getGroupName(), "groupName can not be null");
    }
}
