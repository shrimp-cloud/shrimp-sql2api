package com.wkclz.sql2api.manager.service;

import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.exception.BizException;
import com.wkclz.common.exception.UserException;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.mybatis.base.BaseService;
import com.wkclz.mybatis.base.PageQuery;
import com.wkclz.mybatis.bean.PageData;
import com.wkclz.redis.gen.RedisIdGenHelper;
import com.wkclz.sql2api.manager.dao.ApiDefinitionMapper;
import com.wkclz.sql2api.manager.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinition;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition (API 定义) 单表服务类，代码重新生成不覆盖. 只建议完成单表的逻辑，或主表为 api_definition 的逻辑. 其他逻辑放 custom 中
 */
 
@Service
public class ApiDefinitionService extends BaseService<ApiDefinition, ApiDefinitionMapper> {

    @Resource
    private RedisIdGenHelper redisIdGenHelper;

    public PageData<ApiDefinitionDto> definitionPage(ApiDefinitionDto dto) {
        return PageQuery.page(dto, mapper::getDefinitionList);
    }

    public ApiDefinition create(ApiDefinition entity) {
        duplicateCheck(entity);
        if (StringUtils.isBlank(entity.getApiCode())) {
            entity.setApiCode("api_" + redisIdGenHelper.nextShot());
        }
        mapper.insert(entity);
        return entity;
    }

    public ApiDefinition update(ApiDefinition entity) {
        duplicateCheck(entity);
        AssertUtil.notNull(entity.getId(), "请求错误！参数[id]不能为空");
        AssertUtil.notNull(entity.getVersion(), "请求错误！参数[version]不能为空");
        ApiDefinition oldEntity = get(entity.getId());
        if (oldEntity == null) {
            throw BizException.error(ResultStatus.RECORD_NOT_EXIST);
        }
        ApiDefinition.copyIfNotNull(entity, oldEntity);
        updateSelective(oldEntity);
        return oldEntity;
    }

    private void duplicateCheck(ApiDefinition entity) {
        AssertUtil.notNull(entity);
        // 唯一条件为空，直接通过
        if (true) {
            return;
        }
        
        // 唯一条件不为空，请设置唯一条件
        ApiDefinition param = new ApiDefinition();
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
