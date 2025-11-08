package com.wkclz.sql2api.manager.service;

import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.entity.BaseEntity;
import com.wkclz.common.exception.BizException;
import com.wkclz.common.exception.UserException;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.mybatis.base.BaseService;
import com.wkclz.mybatis.base.PageQuery;
import com.wkclz.mybatis.bean.PageData;
import com.wkclz.redis.gen.RedisIdGenHelper;
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinition;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionHis;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionParam;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionResult;
import com.wkclz.sql2api.manager.dao.ApiDefinitionHisMapper;
import com.wkclz.sql2api.manager.dao.ApiDefinitionMapper;
import com.wkclz.sql2api.manager.dao.ApiDefinitionParamMapper;
import com.wkclz.sql2api.manager.dao.ApiDefinitionResultMapper;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition (API 定义) 单表服务类，代码重新生成不覆盖. 只建议完成单表的逻辑，或主表为 api_definition 的逻辑. 其他逻辑放 custom 中
 */
 
@Service
public class ApiDefinitionService extends BaseService<ApiDefinition, ApiDefinitionMapper> {

    @Resource
    private RedisIdGenHelper redisIdGenHelper;
    @Resource
    private ApiDefinitionHisMapper apiDefinitionHisMapper;
    @Resource
    private ApiDefinitionParamMapper apiDefinitionParamMapper;
    @Resource
    private ApiDefinitionResultMapper apiDefinitionResultMapper;


    public ApiDefinition getApiDefinitionByCode(String apiCode) {
        if (StringUtils.isBlank(apiCode)) {
            throw BizException.error("apiCode 不能为空");
        }
        ApiDefinition report = new ApiDefinition();
        report.setApiCode(apiCode);
        return getWithCheck(report);
    }



    public PageData<ApiDefinitionDto> definitionPage(ApiDefinitionDto dto) {
        return PageQuery.page(dto, mapper::getDefinitionList);
    }

    public ApiDefinition create(ApiDefinition entity) {
        duplicateCheck(entity);
        if (StringUtils.isBlank(entity.getApiCode())) {
            entity.setApiCode("api_" + redisIdGenHelper.nextShot());
        }
        mapper.insert(entity);
        // 写历史
        ApiDefinitionHis his = new ApiDefinitionHis();
        BeanUtils.copyProperties(entity, his);
        his.setDataId(entity.getId());
        his.setId(null);
        apiDefinitionHisMapper.insert(his);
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

        if (!entity.getApiCode().equals(oldEntity.getApiCode())) {
            ApiDefinitionParam p1 = new ApiDefinitionParam();
            p1.setApiCode(oldEntity.getApiCode());
            List<ApiDefinitionParam> l1 = apiDefinitionParamMapper.list(p1);
            if (CollectionUtils.isNotEmpty(l1)) {
                for (ApiDefinitionParam pm : l1) {
                    pm.setApiCode(entity.getApiCode());
                }
                apiDefinitionParamMapper.updateBatch(l1);
            }

            ApiDefinitionResult p2 = new ApiDefinitionResult();
            p2.setApiCode(oldEntity.getApiCode());
            List<ApiDefinitionResult> l2 = apiDefinitionResultMapper.list(p2);
            if (CollectionUtils.isNotEmpty(l2)) {
                for (ApiDefinitionResult rt : l2) {
                    rt.setApiCode(entity.getApiCode());
                }
                apiDefinitionResultMapper.updateBatch(l2);
            }
        }

        ApiDefinition.copyIfNotNull(entity, oldEntity);
        updateSelective(oldEntity);

        // 写历史
        ApiDefinitionHis his = new ApiDefinitionHis();
        BeanUtils.copyProperties(oldEntity, his);
        his.setDataId(oldEntity.getId());
        his.setId(null);
        apiDefinitionHisMapper.insert(his);

        return oldEntity;
    }



    @Transactional(rollbackFor = Exception.class)
    public void customDelete(Long id) {
        if (id == null) {
            return;
        }
        ApiDefinition report = get(id);
        if (report == null) {
            return;
        }

        ApiDefinitionParam param = new ApiDefinitionParam();
        param.setApiCode(report.getApiCode());
        List<ApiDefinitionParam> params = apiDefinitionParamMapper.list(param);
        if (CollectionUtils.isNotEmpty(params)) {
            List<Long> ids = params.stream().map(BaseEntity::getId).collect(Collectors.toList());
            param.setIds(ids);
            apiDefinitionParamMapper.delete(param);
        }

        ApiDefinitionResult result = new ApiDefinitionResult();
        result.setApiCode(report.getApiCode());
        List<ApiDefinitionResult> results = apiDefinitionResultMapper.list(result);
        if (CollectionUtils.isNotEmpty(results)) {
            List<Long> ids = results.stream().map(BaseEntity::getId).collect(Collectors.toList());
            result.setIds(ids);
            apiDefinitionResultMapper.delete(result);
        }

        delete(report.getId());
    }


    public List<ApiDefinition> getApiOptions() {
        return mapper.getApiOptions();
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
