package com.wkclz.sql2api.manager.config;

import com.wkclz.mybatis.bean.ColumnInfo;
import com.wkclz.mybatis.bean.IndexInfo;
import com.wkclz.mybatis.bean.TableInfo;
import com.wkclz.sql2api.manager.domain.vo.SqlScriptInfo;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author shrimp
 */
@Slf4j
@Component
@AutoConfigureAfter(SqlSession.class)
public class DatabaseInitRunner implements ApplicationRunner {

    @Resource
    private SqlSession sqlSession;
    @Resource
    private Sql2ApiManagerConfig sql2ApiManagerConfig;
    @Resource
    private DatabaseUpdateHelper databaseUpdateHelper;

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
        List<TableInfo> dbexistTables = databaseUpdateHelper.getTables(tableNames);

        // 新出现的表
        List<String> existTableNames = dbexistTables.stream().map(TableInfo::getTableName).toList();
        List<SqlScriptInfo> newTables = tables.stream().filter(t -> !existTableNames.contains(t.getTableName())).toList();
        List<String> newTableNames = newTables.stream().map(SqlScriptInfo::getTableName).toList();

        // 新表中的数据
        List<SqlScriptInfo> dmls = scripts.stream()
            .filter(t -> "dml".equals(t.getType()))
            .filter(t -> newTableNames.contains(t.getTableName()))
            .toList();

        // 字段处理  existTables ->
        List<SqlScriptInfo> scriptExistTables = tables.stream().filter(t -> existTableNames.contains(t.getTableName())).toList();

        // scriptExistTables 与 dbeExistTables 对比，得到  alter 和 drop 语句
        List<String> statements = handleTable4Alter(scriptExistTables, dbexistTables);

        // alter 处理分类
        List<String> addColumns = statements.stream().filter(t -> t.contains(" ADD COLUMN ")).toList();
        List<String> modifyColumns = statements.stream().filter(t -> t.contains(" MODIFY COLUMN ")).toList();
        List<String> dropColumns = statements.stream().filter(t -> t.contains(" DROP COLUMN ")).toList();
        List<String> addIndexes = statements.stream().filter(t -> t.contains(" ADD ") && t.contains(" INDEX ")).toList();
        List<String> dropIndexes = statements.stream().filter(t -> t.contains(" DROP INDEX ")).toList();

        log.info("init tables and data...");
        // 创建表
        handleTableCreate(newTables);

        // 新表插入新数据
        handleDataInsert(dmls);

        // 索引处理
        executeAlterAddColumns(addColumns);
        executeAlterModifyColumns(modifyColumns);
        executeAlterDropColumns(dropColumns);
        executeAlterAddIndexes(addIndexes);
        executeAlterDropIndexes(dropIndexes);

        log.info("init tables and data  success!");
    }


    /**
     * 处理表结构变更
     * @param scriptTables 脚本中存在的表
     * @param dbTables 数据库中实际存在的表
     */
    private List<String> handleTable4Alter(List<SqlScriptInfo> scriptTables, List<TableInfo> dbTables) {
        // 创建一个映射，方便通过表名查找TableInfo
        Map<String, TableInfo> dbTableMap = dbTables.stream()
                .collect(Collectors.toMap(TableInfo::getTableName, t -> t));

        List<String> alters = new ArrayList<>();
        // 检查现有表结构是否需要变更
        for (SqlScriptInfo scriptTable : scriptTables) {
            String tableName = scriptTable.getTableName();
            TableInfo dbTable = dbTableMap.get(tableName);
            if (dbTable != null && scriptTable.getTableInfo() != null) {
                // 对比表结构，生成ALTER语句
                List<String> alterStatements = compareTableStructure(dbTable, scriptTable.getTableInfo());
                if (!alterStatements.isEmpty()) {
                    log.info("Table {} requires {} schema changes", tableName, alterStatements.size());
                    alters.addAll(alterStatements);
                }
                
                // 对比索引结构，生成索引ALTER语句
                List<String> indexAlterStatements = compareIndexStructure(dbTable, scriptTable.getTableInfo());
                if (!indexAlterStatements.isEmpty()) {
                    log.info("Table {} requires {} index changes", tableName, indexAlterStatements.size());
                    alters.addAll(indexAlterStatements);
                }
            }
        }
        return alters;
    }

    /**
     * 对比表索引差异
     * @param existTable 数据库中现有的表索引
     * @param scriptTable 脚本中的表索引
     * @return ALTER语句列表
     */
    private static List<String> compareIndexStructure(TableInfo existTable, TableInfo scriptTable) {
        List<String> alterStatements = new ArrayList<>();
        
        // 创建现有索引的映射（按索引名分组）
        Map<String, IndexInfo> existIndexes = existTable.getIndexs().stream().collect(Collectors.toMap(IndexInfo::getIndexName, t -> t));

        // 创建脚本索引的映射（按索引名分组）
        Map<String, IndexInfo> scriptIndexes = scriptTable.getIndexs().stream().collect(Collectors.toMap(IndexInfo::getIndexName, t -> t));

        
        // 检查新增或修改的索引
        for (Map.Entry<String, IndexInfo> scriptEntry : scriptIndexes.entrySet()) {
            String indexName = scriptEntry.getKey();
            IndexInfo scriptIndexColumns = scriptEntry.getValue();
            
            // 主键索引特殊处理，这里我们只处理普通索引和唯一索引
            if ("PRIMARY".equals(indexName)) {
                continue;
            }
            
            IndexInfo existIndexColumns = existIndexes.get(indexName);
            
            if (existIndexColumns == null) {
                // 新增索引
                String addIndexSql = generateAddIndexSql(scriptTable.getTableName(), indexName, scriptIndexColumns);
                alterStatements.add(addIndexSql);
            } else {
                // 检查索引是否需要修改（比较列是否一致）
                if (!areIndexesEqual(existIndexColumns, scriptIndexColumns)) {
                    // 先删除再添加索引
                    String dropIndexSql = generateDropIndexSql(scriptTable.getTableName(), indexName);
                    String addIndexSql = generateAddIndexSql(scriptTable.getTableName(), indexName, scriptIndexColumns);
                    alterStatements.add(dropIndexSql);
                    alterStatements.add(addIndexSql);
                }
            }
        }

        // 检查需要删除的索引（在现有表中存在但在脚本中不存在）
        for (Map.Entry<String, IndexInfo> existEntry : existIndexes.entrySet()) {
            String indexName = existEntry.getKey();
            
            // 主键索引特殊处理，这里我们只处理普通索引和唯一索引
            if ("PRIMARY".equals(indexName)) {
                continue;
            }
            if (!scriptIndexes.containsKey(indexName)) {
                // 删除索引
                String dropIndexSql = generateDropIndexSql(scriptTable.getTableName(), indexName);
                alterStatements.add(dropIndexSql);
            }
        }
        return alterStatements;
    }
    
    /**
     * 判断两个索引定义是否相等
     * @param existIndex 现有索引列信息
     * @param scriptIndex 脚本索引列信息
     * @return 是否相等
     */
    private static boolean areIndexesEqual(IndexInfo existIndex, IndexInfo scriptIndex) {
        // 比较索引列数量
        if (existIndex.getColumns().size() != scriptIndex.getColumns().size()) {
            return false;
        }
        
        // 比较索引是否都是唯一索引
        Boolean existNonUnique = existIndex.getNonUnique() == 1;
        Boolean scriptNonUnique = scriptIndex.getNonUnique() == 1;
        if (!Objects.equals(existNonUnique, scriptNonUnique)) {
            return false;
        }
        
        // 比较索引列名称顺序
        List<String> existColumnNames = existIndex.getColumns();
        List<String> scriptColumnNames = scriptIndex.getColumns();
        return Objects.equals(existColumnNames, scriptColumnNames);
    }
    
    /**
     * 生成添加索引的SQL语句
     * @param tableName 表名
     * @param indexName 索引名
     * @param indexColumns 索引列信息
     * @return ADD INDEX语句
     */
    private static String generateAddIndexSql(String tableName, String indexName, IndexInfo indexColumns) {
        StringBuilder sql = new StringBuilder();
        sql.append("ALTER TABLE `").append(tableName).append("` ");
        
        // 判断是否是唯一索引
        Boolean nonUnique = indexColumns.getNonUnique() == 1;
        if (!nonUnique) {
            sql.append("ADD UNIQUE INDEX `").append(indexName).append("` ");
        } else {
            sql.append("ADD INDEX `").append(indexName).append("` ");
        }
        
        // 添加索引列
        sql.append("(");
        sql.append(String.join(",", indexColumns.getColumns()));
        sql.append(")");
        if (StringUtils.isNotBlank(indexColumns.getType())) {
            sql.append(" USING ").append(indexColumns.getType());
        }
        sql.append(";");
        
        return sql.toString();
    }
    
    /**
     * 生成删除索引的SQL语句
     * @param tableName 表名
     * @param indexName 索引名
     * @return DROP INDEX语句
     */
    private static String generateDropIndexSql(String tableName, String indexName) {
        return "ALTER TABLE `" + tableName + "` DROP INDEX `" + indexName + "`;";
    }
    
    /**
     * 对比表结构差异
     * @param existTable 数据库中现有的表结构
     * @param scriptTable 脚本中的表结构
     * @return ALTER语句列表
     */
    private static List<String> compareTableStructure(TableInfo existTable, TableInfo scriptTable) {
        List<String> alterStatements = new ArrayList<>();
        
        // 创建现有列的映射
        Map<String, ColumnInfo> existColumns = existTable.getColumns().stream()
                .collect(Collectors.toMap(ColumnInfo::getColumnName, c -> c));
        
        // 创建脚本列的映射
        Map<String, ColumnInfo> scriptColumns = scriptTable.getColumns().stream()
                .collect(Collectors.toMap(ColumnInfo::getColumnName, c -> c));
        
        // 检查新增或修改的列
        for (ColumnInfo scriptColumn : scriptTable.getColumns()) {
            String columnName = scriptColumn.getColumnName();
            ColumnInfo existColumn = existColumns.get(columnName);
            
            if (existColumn == null) {
                // 新增列
                String addColumnSql = generateAddColumnSql(scriptTable.getTableName(), scriptColumn);
                alterStatements.add(addColumnSql);
            } else {
                // 检查列是否需要修改
                if (!areColumnsEqual(existColumn, scriptColumn)) {
                    String modifyColumnSql = generateModifyColumnSql(scriptTable.getTableName(), scriptColumn);
                    alterStatements.add(modifyColumnSql);
                }
            }
        }

        // 检查需要删除的列（在现有表中存在但在脚本中不存在）
        for (ColumnInfo existColumn : existTable.getColumns()) {
            String columnName = existColumn.getColumnName();
            if (!scriptColumns.containsKey(columnName)) {
                // 删除列
                String dropColumnSql = generateDropColumnSql(scriptTable.getTableName(), columnName);
                alterStatements.add(dropColumnSql);
            }
        }
        return alterStatements;
    }
    
    /**
     * 判断两个列定义是否相等
     * @param existColumn 现有列
     * @param scriptColumn 脚本列
     * @return 是否相等
     */
    private static boolean areColumnsEqual(ColumnInfo existColumn, ColumnInfo scriptColumn) {
        // 比较数据类型
        if (!Objects.equals(existColumn.getDataType(), scriptColumn.getDataType())) {
            return false;
        }
        
        // 比较长度（对于有长度限制的类型）
        if (!Objects.equals(existColumn.getLength(), scriptColumn.getLength())) {
            return false;
        }
        
        // 比较是否可为空
        if (!existColumn.getNotNull().equals(scriptColumn.getNotNull())) {
            return false;
        }
        
        // 比较默认值
        Object a = existColumn.getDefaultValue();
        Object b = scriptColumn.getDefaultValue();
        if ( (a == null && b != null ) || (a != null && b == null ) || (a != null && b != null && !a.toString().equals(b.toString())) ) {
            return false;
        }
        
        // 比较注释
        if (!Objects.equals(existColumn.getColumnComment(), scriptColumn.getColumnComment())) {
            return false;
        }
        
        // 比较是否为自增列
        if (!existColumn.getAutoIncrement().equals(scriptColumn.getAutoIncrement())) {
            return false;
        }
        
        return true;
    }
    
    /**
     * 生成添加列的SQL语句
     * @param tableName 表名
     * @param column 列信息
     * @return ADD COLUMN语句
     */
    private static String generateAddColumnSql(String tableName, ColumnInfo column) {
        StringBuilder sql = new StringBuilder();
        sql.append("ALTER TABLE `").append(tableName).append("` ");
        sql.append("ADD COLUMN `").append(column.getColumnName()).append("` ");
        sql.append(column.getDataType());
        
        // 添加长度（如果有的话）
        if (column.getLength() != null) {
            sql.append("(").append(column.getLength()).append(")");
        }
        
        // 添加UNSIGNED（如果需要）
        if (column.getUnsigned()) {
            sql.append(" UNSIGNED");
        }
        
        // 添加是否可为空
        if (column.getNotNull()) {
            sql.append(" NOT NULL");
        }
        
        // 添加默认值
        if (column.getDefaultValue() != null) {
            sql.append(" DEFAULT '").append(column.getDefaultValue()).append("'");
        }
        
        // 添加注释
        if (column.getColumnComment() != null) {
            sql.append(" COMMENT '").append(column.getColumnComment()).append("'");
        }
        
        // 添加自增（如果需要）
        if (column.getAutoIncrement()) {
            sql.append(" AUTO_INCREMENT");
        }
        
        return sql.toString();
    }
    
    /**
     * 生成修改列的SQL语句
     * @param tableName 表名
     * @param column 列信息
     * @return MODIFY COLUMN语句
     */
    private static String generateModifyColumnSql(String tableName, ColumnInfo column) {
        StringBuilder sql = new StringBuilder();
        sql.append("ALTER TABLE `").append(tableName).append("` ");
        sql.append("MODIFY COLUMN `").append(column.getColumnName()).append("` ");
        sql.append(column.getDataType());
        
        // 添加长度（如果有的话）
        if (column.getLength() != null) {
            sql.append("(").append(column.getLength()).append(")");
        }
        
        // 添加UNSIGNED（如果需要）
        if (column.getUnsigned()) {
            sql.append(" UNSIGNED");
        }
        
        // 添加是否可为空
        if (column.getNotNull()) {
            sql.append(" NOT NULL");
        } else {
            sql.append(" NULL");
        }
        
        // 添加默认值
        if (column.getDefaultValue() != null) {
            sql.append(" DEFAULT '").append(column.getDefaultValue()).append("'");
        }
        
        // 添加注释
        if (column.getColumnComment() != null) {
            sql.append(" COMMENT '").append(column.getColumnComment()).append("'");
        }
        
        // 添加自增（如果需要）
        if (column.getAutoIncrement()) {
            sql.append(" AUTO_INCREMENT");
        }
        
        return sql.toString();
    }
    
    /**
     * 生成删除列的SQL语句
     * @param tableName 表名
     * @param columnName 列名
     * @return DROP COLUMN语句
     */
    private static String generateDropColumnSql(String tableName, String columnName) {
        return "ALTER TABLE `" + tableName + "` DROP COLUMN `" + columnName + "`";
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

    private void executeAlterAddColumns(List<String> addColumns) {
        if (CollectionUtils.isEmpty(addColumns)) {
            return;
        }
        for (String addColumn : addColumns) {
            executeAlterStatement(addColumn);
        }
    }

    private void executeAlterModifyColumns(List<String> modifyColumns) {
        if (CollectionUtils.isEmpty(modifyColumns)) {
            return;
        }
        for (String modifyColumn : modifyColumns) {
            executeAlterStatement(modifyColumn);
        }
    }

    private void executeAlterDropColumns(List<String> dropColumns) {
        if (CollectionUtils.isEmpty(dropColumns)) {
            return;
        }
        for (String dropColumn : dropColumns) {
            executeAlterStatement(dropColumn);
        }
    }

    private void executeAlterAddIndexes(List<String> addIndexes) {
        if (CollectionUtils.isEmpty(addIndexes)) {
            return;
        }
        for (String addIndex : addIndexes) {
            executeAlterStatement(addIndex);
        }
    }

    private void executeAlterDropIndexes(List<String> dropIndexes) {
        if (CollectionUtils.isEmpty(dropIndexes)) {
            return;
        }
        for (String dropIndex : dropIndexes) {
            executeAlterStatement(dropIndex);
        }
    }

    /**
     * 执行ALTER语句
     */
    private void executeAlterStatement(String alterStatement) {
        try {
            String md5 = DigestUtils.md5DigestAsHex(alterStatement.getBytes(StandardCharsets.UTF_8));
            String statementId = "dynamic.alter." + md5;
            Configuration configuration = sqlSession.getConfiguration();
            SqlSource sqlSource = new StaticSqlSource(configuration, alterStatement);
            MappedStatement.Builder statementBuilder = new MappedStatement.Builder(
                configuration,
                statementId,
                sqlSource,
                SqlCommandType.UPDATE
            );
            MappedStatement statement = statementBuilder.build();
            configuration.addMappedStatement(statement);
            sqlSession.update(statementId);
            log.info("Executed alter statement: {}", alterStatement);
        } catch (Exception e) {
            log.error("Failed to execute alter statement: {}", alterStatement, e);
        }
    }

}
