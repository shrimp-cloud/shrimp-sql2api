package com.wkclz.sql2api.engine.service;

import com.wkclz.sql2api.engine.dao.CustomApiDefinitionResultMapper;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionResult;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomApiDefinitionResultService {

    @Resource
    private CustomApiDefinitionResultMapper customApiDefinitionResultMapper;

    public List<ApiDefinitionResult> getApiDefinitionResults(String apiCode) {
        return customApiDefinitionResultMapper.getApiDefinitionResults(apiCode);
    }





}
