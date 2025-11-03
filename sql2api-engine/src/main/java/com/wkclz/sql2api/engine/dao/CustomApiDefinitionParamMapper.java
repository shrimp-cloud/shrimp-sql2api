package com.wkclz.sql2api.engine.dao;

import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CustomApiDefinitionParamMapper {

    List<ApiDefinitionParam> getDefinitionParams(@Param("apiCode") String apiCode);

    List<ApiDefinitionParam> get4Cache();

}
