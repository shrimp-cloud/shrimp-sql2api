package com.wkclz.sql2api.manager.domain.entity;

import com.wkclz.common.annotation.Desc;
import com.wkclz.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;




/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_group (API 分组) 重新生成代码会覆盖
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class ApiGroup extends BaseEntity {

    /**
     * 分组 编码
     */
    @Desc("分组 编码")
    private String groupCode;

    /**
     * 分组 名称
     */
    @Desc("分组 名称")
    private String groupName;


    public static ApiGroup copy(ApiGroup source, ApiGroup target) {
        if (target == null ) { target = new ApiGroup();}
        if (source == null) { return target; }
        target.setId(source.getId());
        target.setGroupCode(source.getGroupCode());
        target.setGroupName(source.getGroupName());
        target.setSort(source.getSort());
        target.setCreateTime(source.getCreateTime());
        target.setCreateBy(source.getCreateBy());
        target.setUpdateTime(source.getUpdateTime());
        target.setUpdateBy(source.getUpdateBy());
        target.setRemark(source.getRemark());
        target.setVersion(source.getVersion());
        return target;
    }

    public static ApiGroup copyIfNotNull(ApiGroup source, ApiGroup target) {
        if (target == null ) { target = new ApiGroup();}
        if (source == null) { return target; }
        if (source.getId() != null) { target.setId(source.getId()); }
        if (source.getGroupCode() != null) { target.setGroupCode(source.getGroupCode()); }
        if (source.getGroupName() != null) { target.setGroupName(source.getGroupName()); }
        if (source.getSort() != null) { target.setSort(source.getSort()); }
        if (source.getCreateTime() != null) { target.setCreateTime(source.getCreateTime()); }
        if (source.getCreateBy() != null) { target.setCreateBy(source.getCreateBy()); }
        if (source.getUpdateTime() != null) { target.setUpdateTime(source.getUpdateTime()); }
        if (source.getUpdateBy() != null) { target.setUpdateBy(source.getUpdateBy()); }
        if (source.getRemark() != null) { target.setRemark(source.getRemark()); }
        if (source.getVersion() != null) { target.setVersion(source.getVersion()); }
        return target;
    }

}

