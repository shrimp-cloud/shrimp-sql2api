package com.wkclz.sql2api.manager.domain.vo;

import com.wkclz.mybatis.bean.TableInfo;
import com.wkclz.mybatis.bean.UpdateInfo;
import lombok.Data;

@Data
public class SqlScriptInfo {

    // file 全名
    private String fileName;

    // ddl, dml
    private String type;

    // 表名
    private String tableName;

    // 脚本
    private String script;


    // 如果 DDL 是一个表
    private TableInfo tableInfo;;

    private UpdateInfo updateInfo;


}
