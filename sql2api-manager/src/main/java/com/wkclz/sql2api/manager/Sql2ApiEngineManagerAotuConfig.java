package com.wkclz.sql2api.manager;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

@AutoConfiguration
@MapperScan({"com.wkclz.sql2api.manager.dao"})
@ComponentScan({"com.wkclz.sql2api.manager"})
public class Sql2ApiEngineManagerAotuConfig {
}
