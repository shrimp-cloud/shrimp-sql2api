package com.wkclz.sql2api.starter.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @author shrimp
 */
@Data
@Configuration
public class Sql2ApiConfig {


    @Value("${spring.profiles.active:")
    private String profilesActive;

    @Value("${sql2api.auto-reset-pwd:[{\"userCode\":\"demo\",\"password\":\"Demo@2026\"}]}")
    private String autoResetPwd;

    @Value("${sql2api.auto-reset-db:0}")
    private Integer autoResetDb;


}
