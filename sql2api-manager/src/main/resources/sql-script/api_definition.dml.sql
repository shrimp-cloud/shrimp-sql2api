
INSERT INTO `api_definition` (`group_code`, `api_code`, `api_name`, `api_method`, `api_uri`, `result_type`, `enable_flag`, `api_script`, `api_script_count_switch`, `api_script_count`, `api_script_autocamel`, `mock_status`, `mock_data`, `sort`, `remark`)
VALUES
('default', 'api_27brmyuu6am', 'demo_list', 'GET', '/demo/list', 'LIST', 1, 'SELECT\n    id,\n    app_code,\n    app_name,\n    domain,\n    auth_type,\n    sort,\n    remark \nFROM\n	auth_app \nWHERE\n    `status` = 1 \n    <if test=\"appCode != null\">AND app_code LIKE CONCAT(\'%\', #{appCode}, \'%\') </if>\n    <if test=\"appName != null\">AND app_name LIKE CONCAT(\'%\', #{appName}, \'%\') </if>\n    <if test=\"authType != null\">AND auth_type = #{authType} </if>\nORDER BY\n    sort ASC,\n    id ASC', 0, NULL, 1, 0, '{\n    \"code\": 1,\n    \"data\": {\n        \"username\": \"虾米\"\n    }\n}', 99, '列表查询示例');

