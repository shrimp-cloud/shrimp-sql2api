package com.wkclz.sql2api.manager.dao;

import com.wkclz.mybatis.bean.ColumnInfo;
import com.wkclz.mybatis.bean.IndexInfo;
import com.wkclz.mybatis.bean.TableInfo;
import com.wkclz.sql2api.manager.domain.vo.TableInfoPo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SchemaMapper {

    List<TableInfo> getTables(TableInfoPo po);

    List<ColumnInfo> getColumns(TableInfoPo po);

    List<IndexInfo> getIndexs(TableInfoPo po);


}
