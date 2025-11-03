package com.wkclz.sql2api.engine.rest;

import com.wkclz.common.annotation.Desc;
import com.wkclz.common.annotation.Router;

@Router("s2a")
public interface Routes {


    @Desc("31. custom-report-列表")
    String CUSTOM_DEFINITION_OPTIONS = "/custom/definition/options";
    @Desc("32. custom-report-详情")
    String CUSTOM_DEFINITION_INFO = "/custom/definition/info";
    @Desc("33. custom-report-执行")
    String CUSTOM_DEFINITION_EXEC = "/custom/definition/exec";
    @Desc("34. custom-report-导出")
    String CUSTOM_DEFINITION_EXPORT = "/custom/definition/export";



    @Desc("next")
    String NEXT = "/sa/**";

}
