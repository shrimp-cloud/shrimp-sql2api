package com.wkclz.sql2api.manager.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @author shrimp
 */
@Data
@Configuration
public class Sql2ApiManagerConfig {

    // 表结构自动维护开关
    @Value("${sql2api.auto-create-table:1}")
    private Integer autoCreateTable;

    @Value("${sql2api.auto-insert-data:1}")
    private Integer autoInsertData;

    @Value("${sql2api.auto-exec-add-column:0}")
    private Integer autoExecAddColumn;

    @Value("${sql2api.auto-exec-modify-column:0}")
    private Integer autoExecModifyColumn;

    @Value("${sql2api.auto-exec-drop-column:0}")
    private Integer autoExecDropColumn;

    @Value("${sql2api.auto-exec-add-index:0}")
    private Integer autoExecAddIndex;

    @Value("${sql2api.auto-exec-drop-index:0}")
    private Integer autoExecDropIndex;



}
