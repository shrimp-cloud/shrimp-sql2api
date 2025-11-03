package com.wkclz.sql2api.manager.rest;

import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.entity.Result;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.sql2api.engine.cache.ApiCache;
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionResultDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionResult;
import com.wkclz.sql2api.manager.service.ApiDefinitionResultService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table api_definition_result (DATA结果) 示例rest 接口，代码重新生成会覆盖
 */
@RestController
@RequestMapping("${sql2api.rest-prefix:/sql2api}")
public class ApiDefinitionResultRest {

    @Resource
    private ApiCache apiCache;
    @Resource
    private ApiDefinitionResultService apiDefinitionesultService;

    /**
     * @api {get} /definition/result/list 21. definition-result-列表
     * @apiGroup DEFINITION_RESULT
     *
     * @apiVersion 0.0.1
     * @apiDescription API接口返回-获取分页
     *
     * @apiParam {String} [apiCode] <code>param</code>报表编码
     * @apiParam {String} [fieldCode] <code>param</code>字段编码
     * @apiParam {String} [fieldName] <code>param</code>字段名称
     * @apiParam {Integer} [width] <code>param</code>宽度
     *
     * @apiParamExample {param} 请求样例:
     * ?id=1
     *
     * @apiSuccess {String} [apiCode] 报表编码
     * @apiSuccess {String} [fieldCode] 字段编码
     * @apiSuccess {String} [fieldName] 字段名称
     * @apiSuccess {Integer} [width] 宽度
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": {
     *         "rows": [
     *             {
     *                 "apiCode": "apiCode",
     *                 "fieldCode": "fieldCode",
     *                 "fieldName": "fieldName",
     *                 "width": "width",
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
    @GetMapping(Routes.DEFINITION_RESULT_LIST)
    public Result apiDefinitionesultList(ApiDefinitionResult entity) {
        AssertUtil.notNull(entity.getApiCode(), "apiCode 不能为空");
        List<ApiDefinitionResult> list = apiDefinitionesultService.definitionResultList(entity);
        return Result.data(list);
    }

    /**
     * @api {post} /definition/result/create 22. definition-result-新增
     * @apiGroup DEFINITION_RESULT
     *
     * @apiVersion 0.0.1
     * @apiDescription API接口返回-新增信息
     *
     * @apiParam {String} [apiCode] <code>body</code>报表编码
     * @apiParam {String} [fieldCode] <code>body</code>字段编码
     * @apiParam {String} [fieldName] <code>body</code>字段名称
     * @apiParam {Integer} [width] <code>body</code>宽度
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
     *      "fieldCode": "fieldCode",
     *      "fieldName": "fieldName",
     *      "width": "width",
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
    @PostMapping(Routes.DEFINITION_RESULT_CREATE)
    public Result apiDefinitionesultCreate(@RequestBody ApiDefinitionResult entity) {

        AssertUtil.notNull(entity.getApiCode(), "apiCode 不能为空");
        AssertUtil.notNull(entity.getFieldType(), "fieldType 不能为空");
        AssertUtil.notNull(entity.getFieldCode(), "fieldCode 不能为空");
        AssertUtil.notNull(entity.getFieldName(), "fieldName 不能为空");
        AssertUtil.notNull(entity.getWidth(), "width 不能为空");
        AssertUtil.notNull(entity.getSort(), "sort 不能为空");

        entity = apiDefinitionesultService.saveWithCheck(entity);
        apiCache.clearCache();
        return Result.data(entity);
    }

    /**
     * @api {post} /definition/result/update 23. definition-result-修改
     * @apiGroup DEFINITION_RESULT
     *
     * @apiVersion 0.0.1
     * @apiDescription API接口返回-更新信息
     *
     * @apiParam {Long} id <code>body</code>ID
     * @apiParam {String} [apiCode] <code>body</code>报表编码
     * @apiParam {String} [fieldCode] <code>body</code>字段编码
     * @apiParam {String} [fieldName] <code>body</code>字段名称
     * @apiParam {Integer} [width] <code>body</code>宽度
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
     *      "fieldCode": "fieldCode",
     *      "fieldName": "fieldName",
     *      "width": "width",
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
    @PostMapping(Routes.DEFINITION_RESULT_UPDATE)
    public Result apiDefinitionesultUpdate(@RequestBody ApiDefinitionResult entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        AssertUtil.notNull(entity.getVersion(), ResultStatus.UPDATE_NO_VERSION.getMsg());

        AssertUtil.notNull(entity.getApiCode(), "apiCode 不能为空");
        AssertUtil.notNull(entity.getFieldType(), "fieldType 不能为空");
        AssertUtil.notNull(entity.getFieldCode(), "fieldCode 不能为空");
        AssertUtil.notNull(entity.getFieldName(), "fieldName 不能为空");
        AssertUtil.notNull(entity.getWidth(), "width 不能为空");
        AssertUtil.notNull(entity.getSort(), "sort 不能为空");

        entity = apiDefinitionesultService.saveWithCheck(entity);
        apiCache.clearCache();
        return Result.data(entity);
    }

    /**
     * @api {post} /definition/result/remove 24. definition-result-删除
     * @apiGroup DEFINITION_RESULT
     *
     * @apiVersion 0.0.1
     * @apiDescription API接口返回-删除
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
    @PostMapping(Routes.DEFINITION_RESULT_REMOVE)
    public Result apiDefinitionesultRemove(@RequestBody ApiDefinitionResult entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        apiDefinitionesultService.deleteWithCheck(entity.getId());
        apiCache.clearCache();
        return Result.data(1);
    }


    /**
     * @api {post} /definition/result/extract 25. definition-result-提取
     * @apiGroup DEFINITION_RESULT
     *
     * @apiVersion 0.0.1
     * @apiDescription API 定义-参数提取
     *
     * @apiParam {String} apiCode <code>body</code>报表编码
     * @apiParam {String} dataScript <code>body</code>报表脚本
     *
     * @apiParamExample {param} 请求样例:
     * {
     *     "apiCode": "apiCode",
     *     "dataScript": "dataScript"
     * }
     *
     * @apiParam {String} [fieldCode] <code>body</code>字段编码
     * @apiParam {String} [fieldName] <code>body</code>字段名称
     * @apiParam {String} [fieldType] <code>body</code>字段类型
     * @apiParam {Integer} [width] <code>body</code>宽度
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": [
     *         {
     *             "fieldCode": "fieldCode",
     *             "fieldName": "fieldName",
     *             "fieldType": "fieldType",
     *             "width": "width"
     *         }
     *     ]
     * }
     *
     */
    @PostMapping(Routes.DEFINITION_RESULT_EXTRACT)
    public Result apiDefinitionesultExtract(@RequestBody ApiDefinitionResultDto dto) {
        AssertUtil.notNull(dto.getApiCode(), "apiCode 不能为空");
        AssertUtil.notNull(dto.getApiScript(), "apiScript 不能为空");
        List<ApiDefinitionResult> results = apiDefinitionesultService.resultsExtract(dto, null);
        return Result.data(results);
    }

}

