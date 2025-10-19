package com.wkclz.sql2api.manager.rest;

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


}
