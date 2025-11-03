package com.wkclz.sql2api.engine.dao;

import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinition;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CustomApiDefinitionMapper {

    List<ApiDefinition> getReportOption(ApiDefinition entity);

    ApiDefinitionDto getBriefByApiCode(@Param("apiCode") String apiCode);
    ApiDefinitionDto getFullByApiCode(@Param("apiCode") String apiCode);

    List<ApiDefinition> get4Cache();

}
