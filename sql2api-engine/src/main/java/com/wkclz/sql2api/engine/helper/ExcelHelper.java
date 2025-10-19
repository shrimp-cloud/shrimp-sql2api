package com.wkclz.sql2api.engine.helper;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.wkclz.sql2api.engine.exception.S2aException;
import org.apache.commons.collections4.CollectionUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

public class ExcelHelper {

    public static String createFile(String name, List<LinkedHashMap> mapList, List<String> dataKeys, List<String> headers) {
        File file = getTempPathFile("excel_export");
        String path =  file.getAbsolutePath();
        return createFile(name, mapList, dataKeys, headers, path);
    }

    public static String createFile(String name, List<LinkedHashMap> mapList, List<String> dataKeys, List<String> headers, String savePath) {
        List<List<String>> excelHeaders = getExcelHeaders(headers);
        String excelPath = savePath + "/" + name + "_" + System.currentTimeMillis() + ".xlsx";

        List<List<Object>> rows = new ArrayList<>();
        for (LinkedHashMap map : mapList) {
            List<Object> row = new ArrayList<>(dataKeys.size());
            for (String key : dataKeys) {
                row.add(map.get(key));
            }
            rows.add(row);
        }

        String sheetName = name.replaceAll("[^a-zA-Z0-9_\u4e00-\u9fa5]", "");
        EasyExcel
            .write(excelPath)
            .head(excelHeaders)
            .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
            .sheet(sheetName)
            .doWrite(rows);
        return excelPath;
    }

    private static List<List<String>> getExcelHeaders(List<String> headers) {
        if (CollectionUtils.isEmpty(headers)) {
            throw S2aException.error("headers can not be null");
        }
        List<List<String>> list = new ArrayList<>();
        for (String header : headers) {
            List<String> h = new ArrayList<>();
            h.add(header);
            list.add(h);
        }
        return list;
    }

    public static void main(String[] args) {
        String name = "test_excel_name.xlsx";
        String savePath = "/Users/shrimp/test";
        List<String> headers = Arrays.asList("aa", "bb");

        List<LinkedHashMap> rows = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            LinkedHashMap row = new LinkedHashMap();
            row.put("aa", "aa" + i);
            row.put("bb", "bbb" + i);
            rows.add(row);
        }

        String file = createFile(name, rows, headers, headers, savePath);
        System.out.println(file);
    }



    public static File getTempPathFile(String customPath) {
        Object o = System.getProperties().get("user.dir");
        String savePath =  o.toString() + "/temp/" + (customPath == null ? "": customPath+"/");
        //文件保存位置
        File saveDir = new File(savePath);
        if (!saveDir.exists()) {
            saveDir.mkdirs();
        }
        return saveDir;
    }


}
