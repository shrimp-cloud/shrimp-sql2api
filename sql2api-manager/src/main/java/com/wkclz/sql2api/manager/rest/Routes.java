package com.wkclz.sql2api.manager.rest;

import com.wkclz.common.annotation.Desc;
import com.wkclz.common.annotation.Router;

@Router("s2a")
public interface Routes {

    String GROUP_PAGE   = "/group/page";
    String GROUP_DETAIL = "/group/detail";
    String GROUP_CREATE = "/group/create";
    String GROUP_UPDATE = "/group/update";
    String GROUP_REMOVE = "/group/remove";
    String GROUP_OPTIONS = "/group/options";


    String DEFINITION_PAGE   = "/definition/page";
    String DEFINITION_DETAIL = "/definition/detail";
    String DEFINITION_CREATE = "/definition/create";
    String DEFINITION_UPDATE = "/definition/update";
    String DEFINITION_REMOVE = "/definition/remove";
    String DEFINITION_TEST = "/definition/test";


    String DEFINITION_HIS_PAGE   = "/definition/his/page";
    String DEFINITION_HIS_DETAIL = "/definition/his/detail";


    String DEFINITION_PARAM_LIST   = "/definition/param/list";
    String DEFINITION_PARAM_CREATE = "/definition/param/create";
    String DEFINITION_PARAM_UPDATE = "/definition/param/update";
    String DEFINITION_PARAM_REMOVE = "/definition/param/remove";
    String DEFINITION_PARAM_EXTRACT = "/definition/param/extract";


    String DEFINITION_RESULT_LIST   = "/definition/result/list";
    String DEFINITION_RESULT_CREATE = "/definition/result/create";
    String DEFINITION_RESULT_UPDATE = "/definition/result/update";
    String DEFINITION_RESULT_REMOVE = "/definition/result/remove";
    String DEFINITION_RESULT_EXTRACT = "/definition/result/extract";




    @Desc("31. custom-report-列表")
    String CUSTOM_DEFINITION_OPTIONS = "/custom/definition/options";
    @Desc("32. custom-report-详情")
    String CUSTOM_DEFINITION_INFO = "/custom/definition/info";
    @Desc("33. custom-report-执行")
    String CUSTOM_DEFINITION_EXEC = "/custom/definition/exec";
    @Desc("34. custom-report-导出")
    String CUSTOM_DEFINITION_EXPORT = "/custom/definition/export";



}
