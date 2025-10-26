package com.wkclz.sql2api.engine.service;

import com.wkclz.sql2api.engine.dao.CustomApiDefinitionParamMapper;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionParam;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomApiDefinitionParamService {

    @Resource
    private CustomApiDefinitionParamMapper customApiDefinitionParamMapper;

    public List<ApiDefinitionParam> getDefinitionParams(String apiCode) {
        return customApiDefinitionParamMapper.getDefinitionParams(apiCode);
    }


}
