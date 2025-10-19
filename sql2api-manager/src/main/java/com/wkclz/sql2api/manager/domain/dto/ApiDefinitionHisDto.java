package com.wkclz.sql2api.manager.domain.dto;

import com.wkclz.sql2api.manager.domain.entity.ApiDefinitionHis;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_his (API 定义 历史) 数据库实例扩展，代码重新生成不覆盖
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class ApiDefinitionHisDto extends ApiDefinitionHis {




    /**
     * entity 转 Dto
     * @param source
     * @return
     */
    public static ApiDefinitionHisDto copy(ApiDefinitionHis source) {
        ApiDefinitionHisDto target = new ApiDefinitionHisDto();
        ApiDefinitionHis.copy(source, target);
        return target;
    }
}

