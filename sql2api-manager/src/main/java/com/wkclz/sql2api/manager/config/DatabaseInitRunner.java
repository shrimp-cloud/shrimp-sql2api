package com.wkclz.sql2api.manager.config;

import com.wkclz.sql2api.manager.domain.vo.SqlScriptInfo;
import com.wkclz.sql2api.manager.domain.vo.TableInfoPo;
import com.wkclz.sql2api.manager.helper.DatabaseUpdateHelper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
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

        // 筛选缺失的表
        List<String> tableNames = scripts.stream()
            .filter(t -> "ddl".equals(t.getType()))
            .map(SqlScriptInfo::getTableName)
            .toList();

        List<String> notExistTables = getNotExistTables(tableNames);

        // 表已创建情况，将不会再创建表，和不再初始化数据
        if (CollectionUtils.isEmpty(notExistTables)) {
            return;
        }

        log.info("init tables and data...");
        // 创建表
        scripts.forEach(t -> execCreateTableDdl(t, notExistTables));
        // 数据入库
        scripts.forEach(t -> execInsertDml(t, notExistTables));
        log.info("init tables and data  success!");
    }

    // 获取已经存在的表
    private List<String> getNotExistTables(List<String> tableNames) {
        List<TableInfoPo> existTables = databaseUpdateHelper.getTables(tableNames);
        List<String> existTableNames = existTables.stream().map(TableInfoPo::getTableName).toList();
        return tableNames.stream().filter(t -> !existTableNames.contains(t)).toList();
    }

    // 创建表
    private void execCreateTableDdl(SqlScriptInfo info, List<String> notExistTables) {
        if (info == null || !"ddl".equals(info.getType()) || org.apache.commons.lang3.StringUtils.isBlank(info.getScript())) {
            return;
        }
        String tableName = info.getTableName();
        if (!notExistTables.contains(tableName)) {
            return;
        }
        String ddl = info.getScript();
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

    // 初始化数据
    private void execInsertDml(SqlScriptInfo info, List<String> notExistTables) {
        if (!"dml".equals(info.getType()) || StringUtils.isBlank(info.getScript())) {
            return;
        }

        // 已经存在的表，不再初始化数据
        if (!notExistTables.contains(info.getTableName())) {
            return;
        }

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