package com.wkclz.sql2api.manager.config;

import com.wkclz.mybatis.bean.TableInfo;
import com.wkclz.sql2api.manager.domain.vo.SqlScriptInfo;
import com.wkclz.sql2api.manager.helper.DatabaseUpdateHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.ibatis.builder.StaticSqlSource;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.SqlCommandType;
import org.apache.ibatis.mapping.SqlSource;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSession;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * @author shrimp
 */
@Slf4j
@Component
@AutoConfigureAfter(SqlSession.class)
public class DatabaseInitRunner implements ApplicationRunner {

    @Resource
    private DatabaseUpdateHelper databaseUpdateHelper;
    @Resource
    private SqlSession sqlSession;
    @Resource
    private Sql2ApiManagerConfig sql2ApiManagerConfig;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 开关
        Integer autoCreateTable = sql2ApiManagerConfig.getAutoCreateTable();
        if (autoCreateTable == null || autoCreateTable != 1) {
            return;
        }

        // 获取所有 DDL 脚本
        List<SqlScriptInfo> scripts = DatabaseUpdateHelper.scanSqlScripts();
        if (scripts.isEmpty()) {
            log.debug("tables can not be scan!");
            return;
        }
        // 获取已存在的表信息
        List<SqlScriptInfo> tables = scripts.stream().filter(t -> "ddl".equals(t.getType())).toList();
        List<String> tableNames = tables.stream().map(SqlScriptInfo::getTableName).toList();
        List<TableInfo> existTables = databaseUpdateHelper.getTables(tableNames);

        // 新出现的表
        List<String> existTableNames = existTables.stream().map(TableInfo::getTableName).toList();
        List<SqlScriptInfo> newTables = tables.stream().filter(t -> !existTableNames.contains(t.getTableName())).toList();
        List<String> newTableNames = newTables.stream().map(SqlScriptInfo::getTableName).toList();

        // 新表中的数据
        List<SqlScriptInfo> dmls = scripts.stream()
            .filter(t -> "dml".equals(t.getType()))
            .filter(t -> newTableNames.contains(t.getTableName()))
            .toList();

        // 字段处理  existTables ->
        List<SqlScriptInfo> scriptExistTables = tables.stream().filter(t -> existTableNames.contains(t.getTableName())).toList();
        // scriptExistTables 与 existTables 对比，得到  alter 和 drop 语句






        log.info("init tables and data...");
        // 创建表
        // handleTableCreate(newTables);
        // 新表插入新数据
        // handleTableAlter(dmls);
        // 旧表，字段处理

        log.info("init tables and data  success!");
    }


    // 创建表
    private void handleTableCreate(List<SqlScriptInfo> infos) {
        if (CollectionUtils.isEmpty(infos)) {
            return;
        }
        for (SqlScriptInfo table : infos) {
            String tableName = table.getTableName();
            String ddl = table.getScript();
            String md5 = DigestUtils.md5DigestAsHex(ddl.getBytes(StandardCharsets.UTF_8));
            String statementId = "dynamic.ddl." + tableName + "." + md5;
            Configuration configuration = sqlSession.getConfiguration();
            SqlSource sqlSource = new StaticSqlSource(configuration, ddl);
            MappedStatement.Builder statementBuilder = new MappedStatement.Builder(
                configuration,
                statementId,
                sqlSource,
                SqlCommandType.UPDATE
            );
            MappedStatement statement = statementBuilder.build();
            configuration.addMappedStatement(statement);
            sqlSession.update(statementId);
            log.info("created table: {}", tableName);
        }
    }

    private void handleTableAlter(List<SqlScriptInfo> infos) {
        if (CollectionUtils.isEmpty(infos)) {
            return;
        }
    }

    // 初始化数据
    private void handleDataInsert(List<SqlScriptInfo> infos) {
        if (CollectionUtils.isEmpty(infos)) {
            return;
        }
        for (SqlScriptInfo info : infos) {
            String dml = info.getScript();
            // 初始化数据
            String fileName = info.getFileName();
            String md5 = DigestUtils.md5DigestAsHex(dml.getBytes(StandardCharsets.UTF_8));
            String statementId = "dynamic.dml." + fileName + "." + md5;
            Configuration configuration = sqlSession.getConfiguration();
            SqlSource sqlSource = new StaticSqlSource(configuration, dml);
            MappedStatement.Builder statementBuilder = new MappedStatement.Builder(
                configuration,
                statementId,
                sqlSource,
                SqlCommandType.UPDATE
            );
            MappedStatement statement = statementBuilder.build();
            configuration.addMappedStatement(statement);
            sqlSession.update(statementId);
            log.info("exec dml: {}.{}", fileName, md5);
        }
    }

}
