package com.wkclz.sql2api.manager.dao;

import com.wkclz.mybatis.base.BaseMapper;
import com.wkclz.sql2api.manager.domain.dto.ApiGroupDto;
import com.wkclz.sql2api.manager.domain.entity.ApiGroup;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ApiGroupMapper extends BaseMapper<ApiGroup> {

    List<ApiGroupDto> getApiGroupList(ApiGroupDto dto);
    List<ApiGroup> getOptions();

}
