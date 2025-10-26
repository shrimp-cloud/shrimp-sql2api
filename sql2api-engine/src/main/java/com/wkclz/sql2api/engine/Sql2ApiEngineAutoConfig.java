package com.wkclz.sql2api.engine;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

@AutoConfiguration
@MapperScan({"com.wkclz.sql2api.engine.dao"})
@ComponentScan({"com.wkclz.sql2api.engine"})
public class Sql2ApiEngineAutoConfig {
}