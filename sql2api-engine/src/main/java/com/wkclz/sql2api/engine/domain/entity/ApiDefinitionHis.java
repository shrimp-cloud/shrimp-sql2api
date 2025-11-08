package com.wkclz.sql2api.engine.domain.entity;

import com.wkclz.common.annotation.Desc;
import com.wkclz.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;




/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_his (API 定义) 重新生成代码会覆盖
 */

@Data
@EqualsAndHashCode(callSuper = false)
public class ApiDefinitionHis extends BaseEntity {

    /**
     * 原数据ID
     */
    @Desc("原数据ID")
    private Long dataId;

    /**
     * API 分组编码
     */
    @Desc("API 分组编码")
    private String groupCode;

    /**
     * API 编码
     */
    @Desc("API 编码")
    private String apiCode;

    /**
     * API 名称
     */
    @Desc("API 名称")
    private String apiName;

    /**
     * API 方法
     */
    @Desc("API 方法")
    private String apiMethod;

    /**
     * API 路径
     */
    @Desc("API 路径")
    private String apiUri;

    /**
     * 返回值类型,OBJECT/LIST/PAGE
     */
    @Desc("返回值类型,OBJECT/LIST/PAGE")
    private String resultType;

    /**
     * 启用状态
     */
    @Desc("启用状态")
    private Integer enableFlag;

    /**
     * API 脚本
     */
    @Desc("API 脚本")
    private String apiScript;

    /**
     * Count 脚本开关
     */
    @Desc("Count 脚本开关")
    private Integer apiScriptCountSwitch;

    /**
     * API 脚本-COUNT
     */
    @Desc("API 脚本-COUNT")
    private String apiScriptCount;

    /**
     * 脚本自动驼峰
     */
    @Desc("脚本自动驼峰")
    private Integer apiScriptAutocamel;

    /**
     * Mock状态
     */
    @Desc("Mock状态")
    private Integer mockStatus;

    /**
     * Mock数据
     */
    @Desc("Mock数据")
    private String mockData;


    public static ApiDefinitionHis copy(ApiDefinitionHis source, ApiDefinitionHis target) {
        if (target == null ) { target = new ApiDefinitionHis();}
        if (source == null) { return target; }
        target.setId(source.getId());
        target.setDataId(source.getDataId());
        target.setGroupCode(source.getGroupCode());
        target.setApiCode(source.getApiCode());
        target.setApiName(source.getApiName());
        target.setApiMethod(source.getApiMethod());
        target.setApiUri(source.getApiUri());
        target.setResultType(source.getResultType());
        target.setEnableFlag(source.getEnableFlag());
        target.setApiScript(source.getApiScript());
        target.setApiScriptCountSwitch(source.getApiScriptCountSwitch());
        target.setApiScriptCount(source.getApiScriptCount());
        target.setApiScriptAutocamel(source.getApiScriptAutocamel());
        target.setMockStatus(source.getMockStatus());
        target.setMockData(source.getMockData());
        target.setSort(source.getSort());
        target.setCreateTime(source.getCreateTime());
        target.setCreateBy(source.getCreateBy());
        target.setUpdateTime(source.getUpdateTime());
        target.setUpdateBy(source.getUpdateBy());
        target.setRemark(source.getRemark());
        target.setVersion(source.getVersion());
        return target;
    }

    public static ApiDefinitionHis copyIfNotNull(ApiDefinitionHis source, ApiDefinitionHis target) {
        if (target == null ) { target = new ApiDefinitionHis();}
        if (source == null) { return target; }
        if (source.getId() != null) { target.setId(source.getId()); }
        if (source.getDataId() != null) { target.setDataId(source.getDataId()); }
        if (source.getGroupCode() != null) { target.setGroupCode(source.getGroupCode()); }
        if (source.getApiCode() != null) { target.setApiCode(source.getApiCode()); }
        if (source.getApiName() != null) { target.setApiName(source.getApiName()); }
        if (source.getApiMethod() != null) { target.setApiMethod(source.getApiMethod()); }
        if (source.getApiUri() != null) { target.setApiUri(source.getApiUri()); }
        if (source.getResultType() != null) { target.setResultType(source.getResultType()); }
        if (source.getEnableFlag() != null) { target.setEnableFlag(source.getEnableFlag()); }
        if (source.getApiScript() != null) { target.setApiScript(source.getApiScript()); }
        if (source.getApiScriptCountSwitch() != null) { target.setApiScriptCountSwitch(source.getApiScriptCountSwitch()); }
        if (source.getApiScriptCount() != null) { target.setApiScriptCount(source.getApiScriptCount()); }
        if (source.getApiScriptAutocamel() != null) { target.setApiScriptAutocamel(source.getApiScriptAutocamel()); }
        if (source.getMockStatus() != null) { target.setMockStatus(source.getMockStatus()); }
        if (source.getMockData() != null) { target.setMockData(source.getMockData()); }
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

