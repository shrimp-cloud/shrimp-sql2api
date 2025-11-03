package com.wkclz.sql2api.engine.dao;

import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface CustomApiDefinitionResultMapper {

    List<ApiDefinitionResult> getApiDefinitionResults(@Param("apiCode") String apiCode);

    List<ApiDefinitionResult> get4Cache();

}

