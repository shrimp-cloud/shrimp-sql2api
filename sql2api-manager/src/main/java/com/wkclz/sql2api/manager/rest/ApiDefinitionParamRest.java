package com.wkclz.sql2api.manager.rest;

import com.wkclz.common.emuns.ResultStatus;
import com.wkclz.common.entity.Result;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.sql2api.engine.cache.ApiCache;
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionParamDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionParam;
import com.wkclz.sql2api.manager.service.ApiDefinitionParamService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table mdm_definition_param (DATA参数) 示例rest 接口，代码重新生成会覆盖
 */
@RestController
@RequestMapping("${sql2api.rest-prefix:/sql2api}")
public class ApiDefinitionParamRest {

    @Resource
    private ApiCache apiCache;
    @Resource
    private ApiDefinitionParamService apiDefinitionParamService;

    /**
     * @api {get} /definition/param/list 11. definition-param-列表
     * @apiGroup REPORT
     *
     * @apiVersion 0.0.1
     * @apiDescription DATA参数-获取分页
     *
     * @apiParam {String} [apiCode] <code>param</code>报表编码
     * @apiParam {String} [fieldCode] <code>param</code>字段编码
     * @apiParam {String} [fieldName] <code>param</code>字段名称
     * @apiParam {String} [fieldType] <code>param</code>参数类型
     *
     * @apiParamExample {param} 请求样例:
     * ?id=1
     *
     * @apiSuccess {String} [apiCode] 报表编码
     * @apiSuccess {String} [fieldCode] 字段编码
     * @apiSuccess {String} [fieldName] 字段名称
     * @apiSuccess {String} [fieldType] 参数类型
     * @apiSuccess {String} [placeholder] 输入提示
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
     *                 "fieldType": "fieldType",
     *                 "placeholder": "placeholder",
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
    @GetMapping(Routes.DEFINITION_PARAM_LIST)
    public Result apiDefinitionParamList(ApiDefinitionParam entity) {
        AssertUtil.notNull(entity.getApiCode(), "apiCode 不能为空");
        List<ApiDefinitionParam> list = apiDefinitionParamService.definitionParamList(entity);
        return Result.data(list);
    }

    /**
     * @api {post} /definition/param/create 12. definition-param-新增
     * @apiGroup REPORT
     *
     * @apiVersion 0.0.1
     * @apiDescription DATA参数-新增信息
     *
     * @apiParam {String} [apiCode] <code>body</code>报表编码
     * @apiParam {String} [fieldCode] <code>body</code>字段编码
     * @apiParam {String} [fieldName] <code>body</code>字段名称
     * @apiParam {String} [fieldType] <code>body</code>参数类型
     * @apiParam {String} [placeholder] <code>body</code>输入提示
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
     *      "fieldType": "fieldType",
     *      "placeholder": "placeholder",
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
    @PostMapping(Routes.DEFINITION_PARAM_CREATE)
    public Result apiDefinitionParamCreate(@RequestBody ApiDefinitionParam entity) {
        AssertUtil.notNull(entity.getApiCode(), "apiCode 不能为空");
        AssertUtil.notNull(entity.getFieldCode(), "fieldCode 不能为空");
        AssertUtil.notNull(entity.getFieldName(), "fieldName 不能为空");
        AssertUtil.notNull(entity.getFieldType(), "fieldType 不能为空");
        AssertUtil.notNull(entity.getSort(), "sort 不能为空");
        entity = apiDefinitionParamService.saveWithCheck(entity);
        apiCache.clearCache();
        return Result.data(entity);
    }

    /**
     * @api {post} /definition/param/update 13. definition-param-修改
     * @apiGroup REPORT
     *
     * @apiVersion 0.0.1
     * @apiDescription DATA参数-更新信息
     *
     * @apiParam {Long} id <code>body</code>ID
     * @apiParam {String} [apiCode] <code>body</code>报表编码
     * @apiParam {String} [fieldCode] <code>body</code>字段编码
     * @apiParam {String} [fieldName] <code>body</code>字段名称
     * @apiParam {String} [fieldType] <code>body</code>参数类型
     * @apiParam {String} [placeholder] <code>body</code>输入提示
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
     *      "fieldType": "fieldType",
     *      "placeholder": "placeholder",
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
    @PostMapping(Routes.DEFINITION_PARAM_UPDATE)
    public Result apiDefinitionParamUpdate(@RequestBody ApiDefinitionParam entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        AssertUtil.notNull(entity.getVersion(), ResultStatus.UPDATE_NO_VERSION.getMsg());

        AssertUtil.notNull(entity.getApiCode(), "apiCode 不能为空");
        AssertUtil.notNull(entity.getFieldCode(), "fieldCode 不能为空");
        AssertUtil.notNull(entity.getFieldName(), "fieldName 不能为空");
        AssertUtil.notNull(entity.getFieldType(), "fieldType 不能为空");
        AssertUtil.notNull(entity.getSort(), "sort 不能为空");

        entity = apiDefinitionParamService.saveWithCheck(entity);
        apiCache.clearCache();
        return Result.data(entity);
    }

    /**
     * @api {post} /definition/param/remove 14. definition-param-删除
     * @apiGroup REPORT
     *
     * @apiVersion 0.0.1
     * @apiDescription DATA参数-删除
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
    @PostMapping(Routes.DEFINITION_PARAM_REMOVE)
    public Result apiDefinitionParamRemove(@RequestBody ApiDefinitionParam entity) {
        AssertUtil.notNull(entity.getId(), ResultStatus.PARAM_NO_ID.getMsg());
        apiDefinitionParamService.deleteWithCheck(entity.getId());
        apiCache.clearCache();
        return Result.data(1);
    }



    /**
     * @api {post} /definition/param/extract 15. definition-param-提取
     * @apiGroup REPORT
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
     * @apiParam {String} [placeholder] <code>body</code>Placeholder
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
     *             "placeholder": "placeholder",
     *             "width": "width"
     *         }
     *     ]
     * }
     *
     */
    @PostMapping(Routes.DEFINITION_PARAM_EXTRACT)
    public Result apiDefinitionParamExtract(@RequestBody ApiDefinitionParamDto dto) {
        AssertUtil.notNull(dto.getApiCode(), "apiCode 不能为空");
        AssertUtil.notNull(dto.getApiScript(), "apiScript 不能为空");
        List<ApiDefinitionParam> params = apiDefinitionParamService.paramsExtract(dto);
        return Result.data(params);
    }

}

