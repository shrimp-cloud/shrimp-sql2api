package com.wkclz.sql2api.manager.domain.dto;

import com.wkclz.sql2api.manager.domain.entity.ApiGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_group (API 分组) 数据库实例扩展，代码重新生成不覆盖
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class ApiGroupDto extends ApiGroup {




    /**
     * entity 转 Dto
     * @param source
     * @return
     */
    public static ApiGroupDto copy(ApiGroup source) {
        ApiGroupDto target = new ApiGroupDto();
        ApiGroup.copy(source, target);
        return target;
    }
}

