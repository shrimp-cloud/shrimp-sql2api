package com.wkclz.sql2api.engine.rest;

import com.alibaba.fastjson2.JSON;
import com.wkclz.common.entity.Result;
import com.wkclz.common.exception.BizException;
import com.wkclz.common.utils.JsUtil;
import com.wkclz.mybatis.bean.PageData;
import com.wkclz.mybatis.helper.MyBatisHelper;
import com.wkclz.sql2api.engine.cache.ApiCache;
import com.wkclz.sql2api.engine.domain.dto.ApiDefinitionDto;
import com.wkclz.sql2api.engine.domain.entity.ApiDefinitionParam;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping(Routes.NEXT)
public class CustomSqlApiRest {

    @Resource
    private ApiCache apiCache;

    @RequestMapping
    public Result sa(HttpServletRequest request, HttpServletResponse response) {

        // 匹配接口
        ApiDefinitionDto api = getApi(request, response);
        if (api == null) {
            return null;
        }

        Integer mockStatus = api.getMockStatus();
        if (mockStatus == 1) {
            if (StringUtils.isBlank(api.getMockData())) {
                return Result.error("接口Mock异常!");
            }
            try {
                String mockData = api.getMockData();
                response.setStatus(HttpStatus.NOT_FOUND.value());
                response.setHeader("Content-Type", "application/json;charset=UTF-8");
                response.getWriter().print(mockData);
                response.getWriter().close();
                return null;
            } catch (IOException e) {
                throw BizException.error(e.getMessage());
            }
        }


        // 获取填充
        Map<String, Object> map = getParams(request);

        // 参数校验
        Result result = checkParam(api, map);
        if (result != null) {
            return result;
        }

        // 执行查询逻辑
        Object data = fetchData(api, map);
        // 返回数据处理

        return Result.data(data);
    }


    private ApiDefinitionDto getApi(HttpServletRequest request, HttpServletResponse response) {
        String method = request.getMethod();
        String uri = request.getRequestURI();
        uri = uri.substring(3);
        ApiDefinitionDto api = apiCache.getApi(method, uri);
        if (api != null) {
            return api;
        }
        try {
            response.setStatus(HttpStatus.NOT_FOUND.value());
            Result result = new Result<>();
            result.setRequestTime(null);
            result.setResponseTime(null);
            result.setCostTime(null);
            result.setCode(response.getStatus());
            String string = JSON.toJSONString(result);
            response.setHeader("Content-Type", "application/json;charset=UTF-8");
            response.getWriter().print(string);
            response.getWriter().close();
            return null;
        } catch (IOException e) {
            throw BizException.error(e.getMessage());
        }
    }

    private Map<String, Object> getParams(HttpServletRequest request) {
        Map<String, Object> map = new HashMap<>();

        Enumeration<String> names = request.getParameterNames();
        while (names.hasMoreElements()) {
            String name = names.nextElement();
            String value = request.getParameter(name);
            map.put(name, value);
        }
        return map;
    }

    private Result checkParam(ApiDefinitionDto api, Map<String, Object> map) {
        List<ApiDefinitionParam> params = api.getParams();
        if (CollectionUtils.isEmpty(params)) {
            return null;
        }

        for (ApiDefinitionParam param : params) {
            String fieldName = param.getFieldName();
            Object valueObj = map.get(fieldName);
            String valueStr = valueObj == null ? null : valueObj.toString();

            // 空判断
            if (param.getRequired() == 1) {
                if (StringUtils.isBlank(valueStr)) {
                    return Result.error(fieldName + "不能为空");
                }
            }

            // 类型判断
            String fieldType = param.getFieldType();
            if (valueStr != null && "number".equals(fieldType)) {
                if (!NumberUtils.isDigits(valueStr)) {
                    return Result.error(fieldName + "必需为数字");
                }
            }
            if (valueStr != null && "datetime".equals(fieldType)) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                try {
                    sdf.parse(valueStr);
                } catch (ParseException e) {
                    return Result.error(fieldName + "必需为时间格式: yyyy-MM-dd HH:mm:ss");
                }
            }

            // 日期格式
            // 长度
            // 大小

            // 字典类型校验
            if (StringUtils.isNotBlank(param.getDictType())) {
                // 暂时不做，一般只用下拉
            }

            if (StringUtils.isNotBlank(param.getValidateScript())) {
                try {
                    String exec = JsUtil.exec(param.getValidateScript(), valueStr);
                    if (StringUtils.isNotBlank(exec)) {
                        return Result.error(exec);
                    }
                } catch (Exception e) {
                    return Result.error("验证规则, js 执行失败,: " + e.getMessage());
                }
            }
        }

        return null;
    }

    private static Object fetchData(ApiDefinitionDto api, Map<String, Object> map) {
        String resultType = api.getResultType();

        String apiScript = api.getApiScript();

        if ("OBJECT".equals(resultType)) {
            List<LinkedHashMap> maps = MyBatisHelper.selectListToCamel(apiScript, map);
            if (maps == null && maps.isEmpty()) {
                return new LinkedHashMap();
            }
            if (maps.size() == 1) {
                return maps.get(0);
            }
            throw BizException.error("more then one rows return!");
        }
        if ("LIST".equals(resultType)) {
            return MyBatisHelper.selectListToCamel(apiScript, map);
        }
        if ("PAGE".equals(resultType)) {
            String apiScriptCount = api.getApiScriptCount();
            if (StringUtils.isBlank(apiScriptCount)) {
                return MyBatisHelper.selectPageToCamel(apiScript, map);
            }

            // 自定义分页
            List<LinkedHashMap> count = MyBatisHelper.selectListToCamel(apiScriptCount, map);
            if (count == null || count.isEmpty()) {
                return PageData.newInstance(1L, 0L, 0L, new ArrayList<>());
            }
            Object o = count.get(0).get("count");
            if (!(o instanceof Number)) {
                return Result.error("错误的 count 脚本");
            }
            Number number = (Number)o;
            int total = number.intValue();
            if (total == 0) {
                return PageData.newInstance(1L, 0L, 0L, new ArrayList<>());
            }

            Object currentObj = map.get("current");
            Object sizeObj = map.get("size");
            Long current = currentObj == null ? 1L : Long.parseLong(currentObj.toString());
            Long size = sizeObj == null ? 10L : Long.parseLong(sizeObj.toString());
            map.put("current", current);
            map.put("size", size);

            if (current < 1) {
                current = 1L;
            }
            if (size < 1) {
                size = 10L;
            }
            Long offset = (current -1 ) * size;
            map.put("offset", offset);

            List<LinkedHashMap> datas = MyBatisHelper.selectListToCamel(apiScript, map);
            return PageData.newInstance(current, size, (long) total, datas);
        }

        throw BizException.error("暂不支持的结果集类型!");
    }

}
