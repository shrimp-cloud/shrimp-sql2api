package com.wkclz.sql2api.manager.service;

import com.wkclz.sql2api.manager.dao.ApiDefinitionResultMapper;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinitionResult;
import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.exception.BizException;
import com.wkclz.common.exception.UserException;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.mybatis.base.BaseService;
import org.springframework.stereotype.Service;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_result (接口结果) 单表服务类，代码重新生成不覆盖. 只建议完成单表的逻辑，或主表为 api_definition_result 的逻辑. 其他逻辑放 custom 中
 */
 
@Service
public class ApiDefinitionResultService extends BaseService<ApiDefinitionResult, ApiDefinitionResultMapper> {

    // 示例方法，可删除
    public Long example() {
        return mapper.example();
    }

    public ApiDefinitionResult create(ApiDefinitionResult entity) {
        duplicateCheck(entity);
        mapper.insert(entity);
        return entity;
    }

    public ApiDefinitionResult update(ApiDefinitionResult entity) {
        duplicateCheck(entity);
        AssertUtil.notNull(entity.getId(), "请求错误！参数[id]不能为空");
        AssertUtil.notNull(entity.getVersion(), "请求错误！参数[version]不能为空");
        ApiDefinitionResult oldEntity = get(entity.getId());
        if (oldEntity == null) {
            throw BizException.error(ResultStatus.RECORD_NOT_EXIST);
        }
        ApiDefinitionResult.copyIfNotNull(entity, oldEntity);
        updateSelective(oldEntity);
        return oldEntity;
    }

    private void duplicateCheck(ApiDefinitionResult entity) {
        AssertUtil.notNull(entity);
        // 唯一条件为空，直接通过
        if (true) {
            return;
        }
        
        // 唯一条件不为空，请设置唯一条件
        ApiDefinitionResult param = new ApiDefinitionResult();
        // 唯一条件
        param = get(param);
        if (param == null) {
            return;
        }
        if (param.getId().equals(entity.getId())) {
            return;
        }
        // 查到有值，为新增或 id 不一样场景，为数据重复
        throw UserException.error(ResultStatus.RECORD_DUPLICATE);
    }

}
