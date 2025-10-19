package com.wkclz.sql2api.manager.rest;

import com.wkclz.common.entity.Result;
import com.wkclz.common.exception.BizException;
import com.wkclz.common.utils.AssertUtil;
import com.wkclz.mybatis.helper.MyBatisHelper;
import com.wkclz.sql2api.manager.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinition;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinitionParam;
import com.wkclz.sql2api.manager.domain.entity.ApiDefinitionResult;
import com.wkclz.sql2api.manager.service.ApiDefinitionParamService;
import com.wkclz.sql2api.manager.service.ApiDefinitionResultService;
import com.wkclz.sql2api.manager.service.ApiDefinitionService;
import com.wkclz.sql2api.manager.service.DefinitionService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Description Create by shrimp-gen
 * @author wangkaicun
 * @table mdm_definition (API定义) 示例rest 接口，代码重新生成会覆盖
 */
@RestController
public class CustomDefinitionRest {

    @Autowired
    private DefinitionService definitionService;
    @Autowired
    private ApiDefinitionService apiDefinitionService;
    @Autowired
    private ApiDefinitionParamService apiDefinitionParamService;
    @Autowired
    private ApiDefinitionResultService apiDefinitionResultService;


    /**
     * @api {get} /custom/definition/options 31. custom-definition-列表
     * @apiGroup REPORT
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
        List<ApiDefinition> list = apiDefinitionService.getReportOption(entity);
        return Result.data(list);
    }


    /**
     * @api {get} /custom/definition/info 32. custom-definition-详情
     * @apiGroup REPORT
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
        AssertUtil.notNull(entity.getApiCode(), "apiCode 不能为空");
        entity = apiDefinitionService.getWithCheck(entity);
        entity.setApiScript(null);

        ApiDefinitionParam param = new ApiDefinitionParam();
        param.setApiCode(entity.getApiCode());
        param.setOrderBy("sort, id");
        List<ApiDefinitionParam> params = apiDefinitionParamService.list(param);

        ApiDefinitionResult result = new ApiDefinitionResult();
        result.setApiCode(entity.getApiCode());
        result.setOrderBy("sort, id");
        List<ApiDefinitionResult> results = apiDefinitionResultService.list(result);

        ApiDefinitionDto dto = ApiDefinitionDto.copy(entity);
        dto.setParams(params);
        dto.setResults(results);
        return Result.data(dto);
    }


    /**
     * @api {get} /custom/definition/exec 33. custom-definition-执行
     * @apiGroup REPORT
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
        ApiDefinition definition =  apiDefinitionService.getApiDefinitionByCode(definitionCodeObj.toString());
        String apiScript = definition.getApiScript();
        String resultType = definition.getResultType();
        Object data = MyBatisHelper.sqlExecutor(resultType, apiScript, map, false);
        return Result.data(data);
    }


    /**
     * @api {post} /custom/definition/export 34. custom-definition-导出
     * @apiGroup REPORT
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
        ApiDefinition definition =  apiDefinitionService.getApiDefinitionByCode(definitionCodeObj.toString());
        definitionService.definitionExport(response, definition, map);
    }


}

