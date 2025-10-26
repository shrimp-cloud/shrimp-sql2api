package com.wkclz.sql2api.engine.service;

import com.wkclz.sql2api.engine.dao.CustomApiDefinitionMapper;
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinition;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomApiDefinitionService {

    @Resource
    private CustomApiDefinitionMapper customApiDefinitionMapper;


    public List<ApiDefinition> getReportOption(ApiDefinition entity) {
        return customApiDefinitionMapper.getReportOption(entity);
    }

    public ApiDefinitionDto getDetailByApiCode(String apiCode) {
        return customApiDefinitionMapper.getDetailByApiCode(apiCode);
    }

    public ApiDefinitionDto getFullByApiCode(String apiCode) {
        return customApiDefinitionMapper.getFullByApiCode(apiCode);
    }



}
