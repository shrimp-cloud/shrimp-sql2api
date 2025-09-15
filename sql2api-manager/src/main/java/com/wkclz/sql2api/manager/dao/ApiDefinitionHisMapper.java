package com.wkclz.sql2api.manager.dao;

import com.wkclz.mybatis.base.BaseMapper;
import com.wkclz.sql2api.manager.domain.dto.ApiDefinitionHisDto;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinitionHis;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ApiDefinitionHisMapper extends BaseMapper<ApiDefinitionHis> {

    List<ApiDefinitionHisDto> getDefinitionHisList(ApiDefinitionHisDto dto);

}
