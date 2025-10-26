package com.wkclz.sql2api.engine.rest;

import com.wkclz.common.entity.Result;
import com.wkclz.common.exception.BizException;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.mybatis.helper.MyBatisHelper;
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinition;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionParam;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionResult;
import com.wkclz.sql2api.engine.service.CustomApiDefinitionParamService;
import com.wkclz.sql2api.engine.service.CustomApiDefinitionResultService;
import com.wkclz.sql2api.engine.service.CustomApiDefinitionService;
import com.wkclz.sql2api.engine.service.DefinitionService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table mdm_definition (API定义) 示例rest 接口，代码重新生成会覆盖
 */
@AllArgsConstructor
@RestController
public class CustomDefinitionRest {

    private final DefinitionService definitionService;
    private final CustomApiDefinitionService customApiDefinitionService;
    private final CustomApiDefinitionParamService customApiDefinitionParamService;
    private final CustomApiDefinitionResultService customApiDefinitionResultService;



    /**
     * @api {get} /custom/definition/options 1. custom-definition-列表
     * @apiGroup SQL_API_CUSTOM
     *
     * @apiVersion 0.0.1
     * @apiDescription API定义-获取分页
     *
     * @apiParam {String} [definitionType] <code>param</code>报表分类
     *
     * @apiParamExample {param} 请求样例:
     * ?definitionType=xxxx
     *
     * @apiSuccess {String} [definitionCode] 报表编码
     * @apiSuccess {String} [definitionName] 报表名称
     * @apiSuccess {String} [definitionType] 报表类型
     * @apiSuccess {String} [resultType] 返回类型:OBJECT/LIST
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": [
     *         {
     *             "definitionCode": "definitionCode",
     *             "definitionName": "definitionName",
     *             "definitionType": "definitionType",
     *             "resultType": "resultType",
     *         },
     *         ...
     *     ]
     * }
     *
     */
    @GetMapping(Routes.CUSTOM_DEFINITION_OPTIONS)
    public Result customReportOptions(ApiDefinition entity) {
        List<ApiDefinition> list = customApiDefinitionService.getReportOption(entity);
        return Result.data(list);
    }


    /**
     * @api {get} /custom/definition/info 32. custom-definition-详情
     * @apiGroup SQL_API_CUSTOM
     *
     * @apiVersion 0.0.1
     * @apiDescription API定义-获取详情
     *
     * @apiParam {String} definitionCode <code>param</code>报表编码
     *
     * @apiParamExample {param} 请求样例:
     * ?definitionCode=xxxx
     *
     * @apiSuccess {Long} [id] ID
     * @apiSuccess {String} [definitionCode] 报表编码
     * @apiSuccess {String} [definitionName] 报表名称
     * @apiSuccess {String} [definitionType] 报表类型
     * @apiSuccess {String} [dataScript] 数据脚本
     * @apiSuccess {String} [resultType] 返回类型:OBJECT/LIST
     *
     * @apiSuccess {Object[]} [params] 参数列表
     * @apiSuccess {String} [params.definitionCode] 报表编码
     * @apiSuccess {String} [params.fieldCode] 字段编码
     * @apiSuccess {String} [params.fieldName] 字段名称
     * @apiSuccess {String} [params.fieldType] 参数类型
     * @apiSuccess {String} [params.placeholder] 输入提示
     * @apiSuccess {Integer} [params.width] 宽度
     *
     * @apiSuccess {Object[]} [results] 结果列表
     * @apiSuccess {String} [results.definitionCode] 报表编码
     * @apiSuccess {String} [results.fieldCode] 字段编码
     * @apiSuccess {String} [results.fieldName] 字段名称
     * @apiSuccess {Integer} [results.width] 宽度
     *
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": {
     *          "id": "id",
     *          "definitionCode": "definitionCode",
     *          "definitionName": "definitionName",
     *          "definitionType": "definitionType",
     *          "dataScript": "dataScript",
     *          "resultType": "resultType",
     *          "params": [
     *                 "definitionCode": "definitionCode",
     *                 "fieldCode": "fieldCode",
     *                 "fieldName": "fieldName",
     *                 "fieldType": "fieldType",
     *                 "placeholder": "placeholder",
     *                 "width": "width"
     *          ],
     *          "results": [
     *                 "definitionCode": "definitionCode",
     *                 "fieldCode": "fieldCode",
     *                 "fieldName": "fieldName",
     *                 "width": "width"
     *          ]
     *     }
     * }
     *
     */
    @GetMapping(Routes.CUSTOM_DEFINITION_INFO)
    public Result customReportInfo(ApiDefinition entity) {
        String apiCode = entity.getApiCode();
        AssertUtil.notNull(apiCode, "apiCode 不能为空");
        ApiDefinitionDto dto = customApiDefinitionService.getDetailByApiCode(apiCode);

        List<ApiDefinitionParam> params = customApiDefinitionParamService.getDefinitionParams(apiCode);
        List<ApiDefinitionResult> results = customApiDefinitionResultService.getApiDefinitionResults(apiCode);

        dto.setParams(params);
        dto.setResults(results);

        return Result.data(dto);
    }


    /**
     * @api {get} /custom/definition/exec 33. custom-definition-执行
     * @apiGroup SQL_API_CUSTOM
     *
     * @apiVersion 0.0.1
     * @apiDescription API定义-获取详情
     *
     * @apiParam {String} definitionCode <code>param</code>报表编码
     * @apiParam {String} others <code>param</code>报表定义的其他参数
     *
     * @apiParamExample {param} 请求样例:
     * ?definitionCode=xxxx&xxx=xxx
     *
     * @apiSuccess {Object} [josn] 按报表定义，返回可能有 对象，列表，和分页
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": {json}
     * }
     *
     */
    @GetMapping(Routes.CUSTOM_DEFINITION_EXEC)
    public Result customReportExec(@RequestParam Map<String, Object> map) {
        Object definitionCodeObj = map.get("definitionCode");
        if (definitionCodeObj == null || "".equals(definitionCodeObj.toString())) {
            return Result.remind("definitionCode 不能为空");
        }
        String apiCode = definitionCodeObj.toString();
        ApiDefinition definition =  customApiDefinitionService.getFullByApiCode(apiCode);
        String apiScript = definition.getApiScript();
        String resultType = definition.getResultType();
        Object data = MyBatisHelper.sqlExecutor(resultType, apiScript, map, false);
        return Result.data(data);
    }


    /**
     * @api {post} /custom/definition/export 34. custom-definition-导出
     * @apiGroup SQL_API_CUSTOM
     *
     * @apiVersion 0.0.1
     * @apiDescription API定义-获取详情
     *
     * @apiParam {String} definitionCode <code>param</code>报表编码
     * @apiParam {String} others <code>param</code>报表定义的其他参数
     *
     * @apiParamExample {param} 请求样例:
     * ?definitionCode=xxxx&xxx=xxx
     *
     * @apiSuccess {Object} [file] 文件流
     *
     * @apiSuccessExample {json} 返回样例:
     * {
     *     "code": 1,
     *     "data": 文件流
     * }
     *
     */
    @PostMapping(Routes.CUSTOM_DEFINITION_EXPORT)
    public void customReportExport(HttpServletResponse response, @RequestBody Map<String, Object> map) {
        Object definitionCodeObj = map.get("definitionCode");
        if (definitionCodeObj == null || "".equals(definitionCodeObj.toString())) {
            throw BizException.error("definitionCode 不能为空");
        }
        String apiCode = definitionCodeObj.toString();
        ApiDefinition definition =  customApiDefinitionService.getFullByApiCode(apiCode);
        definitionService.definitionExport(response, definition, map);
    }


}

