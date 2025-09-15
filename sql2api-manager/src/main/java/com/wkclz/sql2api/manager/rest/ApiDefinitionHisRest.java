package com.wkclz.sql2api.manager.rest;

import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.entity.Result;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.mybatis.base.PageData;
import com.wkclz.sql2api.manager.domain.dto.ApiDefinitionHisDto;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinitionHis;
import com.wkclz.sql2api.manager.service.ApiDefinitionHisService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author shrimp
 */
@RestController
@RequestMapping("${sql2api.rest-prefix:/sql2api}")
public class ApiDefinitionHisRest {


    @Resource
    private ApiDefinitionHisService apiDefinitionHisService;

    @GetMapping(Routes.DEFINITION_HIS_PAGE)
    public Result definitionHisPage(ApiDefinitionHisDto dto) {
        PageData<ApiDefinitionHisDto> page = apiDefinitionHisService.definitionHisPage(dto);
        return Result.data(page);
    }

    @GetMapping(Routes.DEFINITION_HIS_DETAIL)
    public Result definitionHisDetail(ApiDefinitionHis entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        ApiDefinitionHis ag = apiDefinitionHisService.get(entity.getId());
        return Result.data(ag);
    }
    
}
