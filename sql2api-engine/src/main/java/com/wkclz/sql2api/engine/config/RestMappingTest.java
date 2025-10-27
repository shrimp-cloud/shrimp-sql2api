package com.wkclz.sql2api.engine.config;

import com.wkclz.spring.utils.RestUtil;

public class RestMappingTest {
    public static void main(String[] args) {
        String json = RestUtil.getMappingStr("shrimp-s2a", "com.wkclz.sql2api.engine", null);
        System.out.println(json);
    }

}
