package com.wkclz.sql2api.manager.dao;

import com.wkclz.mybatis.base.BaseMapper;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionResult;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_result (接口结果) DAO 接口，代码重新生成不覆盖
 */

@Mapper
public interface ApiDefinitionResultMapper extends BaseMapper<ApiDefinitionResult> {

    List<ApiDefinitionResult> getDefinitionResultList(ApiDefinitionResult entity);


}

