package com.wkclz.sql2api.manager.dao;

import com.wkclz.mybatis.base.BaseMapper;
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinition;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ApiDefinitionMapper extends BaseMapper<ApiDefinition> {

    List<ApiDefinitionDto> getDefinitionList(ApiDefinitionDto dto);

    List<ApiDefinition> getApiOptions();

}
