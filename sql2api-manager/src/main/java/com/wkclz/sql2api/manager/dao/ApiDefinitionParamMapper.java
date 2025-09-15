package com.wkclz.sql2api.manager.dao;

import com.wkclz.mybatis.base.BaseMapper;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinitionParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ApiDefinitionParamMapper extends BaseMapper<ApiDefinitionParam> {

    List<ApiDefinitionParam> getDefinitionParamList(ApiDefinitionParam entity);

}
