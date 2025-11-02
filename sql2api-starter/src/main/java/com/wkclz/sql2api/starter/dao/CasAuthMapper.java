package com.wkclz.sql2api.starter.dao;

import com.wkclz.auth.common.dto.AuthUserAuthDto;
import com.wkclz.auth.common.entity.AuthUserAuth;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CasAuthMapper {

    List<AuthUserAuth> getUpdatedUser(@Param("userCodes") List<String> userCodes);

    Integer updateUserPassword(AuthUserAuth entity);

}
