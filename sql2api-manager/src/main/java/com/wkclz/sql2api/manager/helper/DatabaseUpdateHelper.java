package com.wkclz.sql2api.manager.helper;

import com.wkclz.common.exception.SysException;
import com.wkclz.mybatis.bean.ColumnInfo;
import com.wkclz.mybatis.bean.IndexInfo;
import com.wkclz.mybatis.bean.TableInfo;
import com.wkclz.mybatis.bean.UpdateInfo;
import com.wkclz.mybatis.helper.SqlHelper;
import com.wkclz.sql2api.manager.dao.SchemaMapper;
import com.wkclz.sql2api.manager.domain.vo.SqlScriptInfo;
import com.wkclz.sql2api.manager.domain.vo.TableInfoPo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StreamUtils;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @author shrimp
 */

@Slf4j
@Component
public class DatabaseUpdateHelper {


    @jakarta.annotation.Resource
    private SchemaMapper schemaMapper;
    @jakarta.annotation.Resource
    private DataSource dataSource;

    // 扫描所有脚本文件
    public static List<SqlScriptInfo> scanSqlScripts() {
        // 读取所有文件
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = null;
        try {
            resources = resolver.getResources("classpath*:sql-script/*.sql");
        } catch (IOException e) {
            throw SysException.error("无法扫描 sql-script 脚本信息: {}", e.getMessage());
        }
        List<SqlScriptInfo> infos = new ArrayList<>();

        for (Resource resource : resources) {
            try (InputStream inputStream = resource.getInputStream()) {
                String script = StreamUtils.copyToString(inputStream, StandardCharsets.UTF_8);
                String[] splitStrs = script.split(";");
                for (String split : splitStrs) {
                    split = split.replaceAll("\\s+", " ").trim();
                    if (split.isEmpty()) {
                        continue;
                    }

                    SqlScriptInfo info = new SqlScriptInfo();
                    info.setFileName(resource.getFilename());
                    info.setScript(split);

                    // DML
                    if (split.startsWith("INSERT") || split.startsWith("insert")) {
                        info.setType("dml");
                        UpdateInfo updateInfo = SqlHelper.getUpdateInfo(split);
                        info.setTableName(updateInfo.getTableName());
                        info.setUpdateInfo(updateInfo);
                    }

                    // DDL
                    if (split.startsWith("CREATE TABLE") || split.startsWith("create table")) {
                        info.setType("ddl");
                        try {
                            TableInfo tableInfo = SqlHelper.getTableInfo(split);
                            formatColumns(tableInfo.getColumns());

                            info.setTableInfo(tableInfo);
                            info.setTableName(tableInfo.getTableName());
                        } catch (Exception e) {
                            log.warn("{} is not a valid DDL script!", split);
                        }
                    }
                    infos.add(info);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return infos;
    }


    public List<TableInfo> getTables(List<String> tablenames) {
        TableInfoPo po = new TableInfoPo();
        po.setTableSchema(getTableSchema());
        po.setTableNames(tablenames);
        List<TableInfo> tables = schemaMapper.getTables(po);
        List<ColumnInfo> columns = schemaMapper.getColumns(po);
        List<IndexInfo> indexs = schemaMapper.getIndexs(po);

        formatColumns(columns);

        for (TableInfo table : tables) {
            // 字段
            List<ColumnInfo> cs = columns.stream()
                .filter(t -> t.getTableName().equals(table.getTableName()))
                .collect(Collectors.toList());
            table.setColumns(cs);
            // 索引筛选
            List<IndexInfo> is = indexs.stream()
                .filter(t -> t.getTableName().equals(table.getTableName()))
                .toList();
            // 索引分组
            Map<String, List<IndexInfo>> idxs = is.stream().collect(Collectors.groupingBy(IndexInfo::getIndexName));
            // 索引合并
            List<IndexInfo> mergedIdx = idxs.values().stream().map(ii -> {
                IndexInfo idx = ii.getFirst();
                List<String> cc = ii.stream().map(IndexInfo::getColumnName).collect(Collectors.toList());
                idx.setColumns(cc);
                idx.setColumnName(null);
                return idx;
            }).toList();
            table.setIndexs(mergedIdx);
        }
        return tables;
    }



    // 获取数据库名
    private String getTableSchema() {
        try {
            Connection connection = dataSource.getConnection();
            if (connection.isClosed()) {
                throw new RuntimeException("数据库连接已关闭!");
            }
            String tableSchema = connection.getCatalog();
            if (StringUtils.isNotBlank(tableSchema)) {
                return tableSchema;
            }
            DatabaseMetaData metaData = connection.getMetaData();
            String datasourceUrl = metaData.getURL();
            Pattern pattern = Pattern.compile("jdbc:mysql://[^/]+/([^ ?/]+)");
            Matcher matcher = pattern.matcher(datasourceUrl);
            if (matcher.find()) {
                return matcher.group(1);
            } else {
                throw new RuntimeException("未从数据库连接信息中发现数据库名,请联系开发者!");
            }
        } catch (SQLException e) {
            throw new RuntimeException("无法从默认数据源中获取数据库连接信息: " + e.getMessage());
        }
    }



    private static void formatColumns(List<ColumnInfo> columns) {
        if (CollectionUtils.isEmpty(columns)) {
            return;
        }
        for (ColumnInfo column : columns) {
            if (column.getAutoIncrement() == null) {
                column.setAutoIncrement(false);
            }
            if (column.getUnsigned() == null) {
                column.setUnsigned(false);
            }
            if (column.getNotNull() == null) {
                column.setNotNull(false);
            }
            if (column.getOnUpdate() == null) {
                column.setOnUpdate(0);
            }
            if ("text".equals(column.getDataType())) {
                column.setLength(null);
            }
            if ("longtext".equals(column.getDataType())) {
                column.setLength(null);
            }
            if ("int".equals(column.getDataType()) && column.getLength() == null) {
                column.setLength(11L);
            }
            if ("bigint".equals(column.getDataType()) && column.getLength() == null) {
                column.setLength(20L);
            }
        }
    }
}
