package com.wkclz.sql2api.manager.rest;

import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.entity.Result;
import com.wkclz.common.exception.BizException;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.common.utils.MapUtil;
import com.wkclz.mybatis.bean.PageData;
import com.wkclz.mybatis.helper.MyBatisHelper;
import com.wkclz.sql2api.engine.cache.ApiCache;
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinition;
import com.wkclz.sql2api.manager.service.ApiDefinitionService;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author shrimp
 */
@RestController
@RequestMapping("${sql2api.rest-prefix:/sql2api}")
public class ApiDefinitionRest {


    @Resource
    private ApiCache apiCache;
    @Resource
    private ApiDefinitionService apiDefinitionService;


    /**
     * @api {get} /definition/page 01. 接口定义-分页
     * @apiGroup DEFINITION
     *
     * @apiVersion 0.0.1
     * @apiDescription API定义-获取分页
     *
     * @apiParam {String} [apiCode] <code>param</code>接口编码
     * @apiParam {String} [apiName] <code>param</code>接口名称
     * @apiParam {String} [reportType] <code>param</code>接口类型
     * @apiParam {String} [apiScript] <code>param</code>数据脚本
     * @apiParam {String} [resultType] <code>param</code>返回类型:OBJECT/LIST
     *
     * @apiParamExample {param} 请求样例:
     * ?id=1
     *
     * @apiSuccess {String} [apiCode] 接口编码
     * @apiSuccess {String} [apiName] 接口名称
     * @apiSuccess {String} [reportType] 接口类型
     * @apiSuccess {String} [apiScript] 数据脚本
     * @apiSuccess {String} [resultType] 返回类型:OBJECT/LIST
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": {
     *         "rows": [
     *             {
     *                 "apiCode": "apiCode",
     *                 "apiName": "apiName",
     *                 "reportType": "reportType",
     *                 "apiScript": "apiScript",
     *                 "resultType": "resultType",
     *             },
     *             ...
     *         ],
     *         "current": 1,
     *         "size": 10,
     *         "total": 1,
     *         "page": 1,
     *     }
     * }
     *
     */

    @GetMapping(Routes.DEFINITION_PAGE)
    public Result definitionPage(ApiDefinitionDto dto) {
        PageData<ApiDefinitionDto> page = apiDefinitionService.definitionPage(dto);
        return Result.data(page);
    }


    /**
     * @api {get} /definition/detail 02. 接口定义-详情
     * @apiGroup DEFINITION
     *
     * @apiVersion 0.0.1
     * @apiDescription API定义-获取详情
     *
     * @apiParam {Long} id <code>param</code>数据Id
     *
     * @apiParamExample {param} 请求样例:
     * ?id=1
     *
     * @apiSuccess {Long} [id] ID
     * @apiSuccess {String} [apiCode] 接口编码
     * @apiSuccess {String} [apiName] 接口名称
     * @apiSuccess {String} [reportType] 接口类型
     * @apiSuccess {String} [apiScript] 数据脚本
     * @apiSuccess {String} [resultType] 返回类型:OBJECT/LIST
     * @apiSuccess {Integer} [sort] 排序
     * @apiSuccess {Date} [createTime] 创建时间
     * @apiSuccess {String} [createBy] 创建人
     * @apiSuccess {Date} [updateTime] 更新时间
     * @apiSuccess {String} [updateBy] 更新人
     * @apiSuccess {String} [remark] 备注
     * @apiSuccess {Integer} [version] 版本号
     * @apiSuccess {Integer} [status] status
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": {
     *          "id": "id",
     *          "apiCode": "apiCode",
     *          "apiName": "apiName",
     *          "reportType": "reportType",
     *          "apiScript": "apiScript",
     *          "resultType": "resultType",
     *          "sort": "sort",
     *          "createTime": "createTime",
     *          "createBy": "createBy",
     *          "updateTime": "updateTime",
     *          "updateBy": "updateBy",
     *          "remark": "remark",
     *          "version": "version",
     *          "status": "status",
     *     }
     * }
     *
     */
    @GetMapping(Routes.DEFINITION_DETAIL)
    public Result definitionDetail(ApiDefinition entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        ApiDefinition ag = apiDefinitionService.get(entity.getId());
        return Result.data(ag);
    }



    /**
     * @api {post} /definition/create 03. 接口定义-新增
     * @apiGroup DEFINITION
     *
     * @apiVersion 0.0.1
     * @apiDescription API定义-新增信息
     *
     * @apiParam {String} [apiCode] <code>body</code>接口编码
     * @apiParam {String} [apiName] <code>body</code>接口名称
     * @apiParam {String} [reportType] <code>body</code>接口类型
     * @apiParam {String} [apiScript] <code>body</code>数据脚本
     * @apiParam {String} [resultType] <code>body</code>返回类型:OBJECT/LIST
     * @apiParam {Integer} [sort] <code>body</code>排序
     * @apiParam {Date} [createTime] <code>body</code>创建时间
     * @apiParam {String} [createBy] <code>body</code>创建人
     * @apiParam {Date} [updateTime] <code>body</code>更新时间
     * @apiParam {String} [updateBy] <code>body</code>更新人
     * @apiParam {String} [remark] <code>body</code>备注
     * @apiParam {Integer} [version] <code>body</code>版本号
     * @apiParam {Integer} [status] <code>body</code>status
     *
     * @apiParamExample {json} 请求样例:
     * {
     *      "apiCode": "apiCode",
     *      "apiName": "apiName",
     *      "reportType": "reportType",
     *      "apiScript": "apiScript",
     *      "resultType": "resultType",
     *      "sort": "sort",
     *      "createTime": "createTime",
     *      "createBy": "createBy",
     *      "updateTime": "updateTime",
     *      "updateBy": "updateBy",
     *      "remark": "remark",
     *      "version": "version",
     *      "status": "status",
     * }
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": ObjectEntity
     * }
     *
     */
    @PostMapping(Routes.DEFINITION_CREATE)
    public Result definitionCreate(@RequestBody ApiDefinition entity) {
        paramCheck(entity);
        ApiDefinition ag = apiDefinitionService.create(entity);
        apiCache.clearCache();
        return Result.data(ag);
    }


    /**
     * @api {post} /definition/update 04. 接口定义-修改
     * @apiGroup DEFINITION
     *
     * @apiVersion 0.0.1
     * @apiDescription API定义-更新信息
     *
     * @apiParam {Long} id <code>body</code>ID
     * @apiParam {String} [apiCode] <code>body</code>接口编码
     * @apiParam {String} [apiName] <code>body</code>接口名称
     * @apiParam {String} [reportType] <code>body</code>接口类型
     * @apiParam {String} [apiScript] <code>body</code>数据脚本
     * @apiParam {String} [resultType] <code>body</code>返回类型:OBJECT/LIST
     * @apiParam {Integer} [sort] <code>body</code>排序
     * @apiParam {Date} [createTime] <code>body</code>创建时间
     * @apiParam {String} [createBy] <code>body</code>创建人
     * @apiParam {Date} [updateTime] <code>body</code>更新时间
     * @apiParam {String} [updateBy] <code>body</code>更新人
     * @apiParam {String} [remark] <code>body</code>备注
     * @apiParam {Integer} [version] <code>body</code>版本号
     * @apiParam {Integer} [status] <code>body</code>status
     *
     * @apiParamExample {json} 请求样例:
     * {
     *      "id": "id",
     *      "apiCode": "apiCode",
     *      "apiName": "apiName",
     *      "reportType": "reportType",
     *      "apiScript": "apiScript",
     *      "resultType": "resultType",
     *      "sort": "sort",
     *      "createTime": "createTime",
     *      "createBy": "createBy",
     *      "updateTime": "updateTime",
     *      "updateBy": "updateBy",
     *      "remark": "remark",
     *      "version": "version",
     *      "status": "status",
     * }
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": ObjectEntity
     * }
     *
     */
    @PostMapping(Routes.DEFINITION_UPDATE)
    public Result definitionUpdate(@RequestBody ApiDefinition entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        AssertUtil.notNull(entity.getVersion(), ResultStatus.UPDATE_NO_VERSION.getMsg());
        paramCheck(entity);
        ApiDefinition ag = apiDefinitionService.update(entity);
        apiCache.clearCache();
        return Result.data(ag);
    }


    /**
     * @api {post} /definition/remove 05. 接口定义-删除
     * @apiGroup DEFINITION
     *
     * @apiVersion 0.0.1
     * @apiDescription API定义-删除
     *
     * @apiParam {Long} [id] <code>body</code> 主键 id
     *
     * @apiParamExample {json} 请求样例:
     * {
     *     "id": 1,
     *     "ids": [1]
     * }
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": 1
     * }
     *
     */
    @PostMapping(Routes.DEFINITION_REMOVE)
    public Result definitionRemove(@RequestBody ApiDefinition entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        Integer d = apiDefinitionService.delete(entity);
        apiCache.clearCache();
        return Result.data(d);
    }


    /**
     * @api {post} /definition/test 06. 接口定义-测试
     * @apiGroup DEFINITION
     *
     * @apiVersion 0.0.1
     * @apiDescription API 定义-SQL测试
     *
     * @apiParam {String} resultType <code>body</code>返回值类型
     * @apiParam {String} apiScript <code>body</code>脚本
     *
     * @apiParamExample {param} 请求样例:
     * {
     *     "apiScript": "select xx",
     *     "resultType": "LIST"
     * }
     *
     * @apiSuccess {Object[]} [data] 返回有三种可能: 对象，列表，分页。数据由脚本和返回类型决定
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": {}
     * }
     *
     */
    @PostMapping(Routes.DEFINITION_TEST)
    public Result definitionTest(@RequestBody Map<String, Object> map) {
        Object resultTypeObj = map.get("resultType");
        if (resultTypeObj == null || "".equals(resultTypeObj.toString())) {
            return Result.remind("resultType 不能为空");
        }
        Object apiScriptObj = map.get("apiScript");
        if (apiScriptObj == null || "".equals(apiScriptObj.toString())) {
            return Result.remind("apiScript 不能为空");
        }
        Object autocamel = map.get("apiScriptAutocamel");
        boolean toCamel = autocamel != null && "1".equals(autocamel.toString());

        String apiScript = apiScriptObj.toString();
        // SQL 风险判断
        boolean pureSelect = MyBatisHelper.isPureSelect(apiScript);
        if (!pureSelect) {
            return Result.error("仅支持 Select！");
        }

        Object data = MyBatisHelper.sqlExecutor(resultTypeObj.toString(), apiScript, map, toCamel);
        if ("OBJECT".equals(resultTypeObj.toString()) && data instanceof LinkedHashMap rt) {
            data = MapUtil.linkedHashMap2List(rt);
        }
        return Result.data(data);
    }

    private static void paramCheck(ApiDefinition entity) {
        Assert.notNull(entity.getGroupCode(), "groupCode can not be null");
        Assert.notNull(entity.getApiName(), "apiName can not be null");
        Assert.notNull(entity.getApiMethod(), "apiMethod can not be null");
        Assert.notNull(entity.getApiName(), "apiName can not be null");
        Assert.notNull(entity.getApiUri(), "apiUri can not be null");
        Assert.notNull(entity.getResultType(), "resultType can not be null");
        if (entity.getEnableFlag() == null) {
            entity.setEnableFlag(1);
        }
        if (entity.getApiScriptAutocamel() == null) {
            entity.setApiScriptAutocamel(1);
        }
        if (entity.getApiScriptCountSwitch() == null) {
            entity.setApiScriptCountSwitch(0);
        }
        if (entity.getMockStatus() == null) {
            entity.setMockStatus(0);
        }
        if (entity.getMockStatus() == 1) {
            Assert.notNull(entity.getMockData(), "mockData can not be null");
        }

        if ("PAGE".equalsIgnoreCase(entity.getResultType()) && entity.getApiScriptCountSwitch() == 1) {
            Assert.notNull(entity.getApiScriptCount(), "apiScriptCount can not be null");
        }

        // SQL 风险判断
        if (StringUtils.isNotBlank(entity.getApiScript())) {
            boolean pureSelect = MyBatisHelper.isPureSelect(entity.getApiScript());
            if (!pureSelect) {
                throw BizException.error("apiScript 仅支持 Select！");
            }
        }
        if (StringUtils.isNotBlank(entity.getApiScriptCount())) {
            boolean pureSelect = MyBatisHelper.isPureSelect(entity.getApiScriptCount());
            if (!pureSelect) {
                throw BizException.error("apiScriptCount 仅支持 Select！");
            }
        }
    }

}
