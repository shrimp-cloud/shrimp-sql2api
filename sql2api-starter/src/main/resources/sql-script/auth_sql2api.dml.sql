
-- auth_app
INSERT INTO `auth_app` (`app_code`, `app_name`, `domain`, `auth_type`, `icon`, `login_bgp`, `sort`, `remark`) VALUES ('shrimp-s2a', '数据接口', 'https://admin.sqlapis.com', 'TOKEN_API_BUTTON', NULL, NULL, 11, 'sql 2 api');

-- auth_tenant_app
INSERT INTO `auth_tenant_app` (`tenant_code`, `app_code`) VALUES ('default', 'shrimp-s2a');

-- auth_role
INSERT INTO `auth_role` (`tenant_code`, `app_code`, `pcode`, `role_code`, `role_name`, `sort`, `remark`) VALUES ('default', 'shrimp-s2a', '0', 'cr_27ay9ymwauj', 'admin', 0, '默认角色，拥有所有权限');

-- auth_res
INSERT INTO `auth_res` (`app_code`, `pcode`, `res_code`, `res_name`, `icon`, `res_type`, `route_path`, `component`, `button_code`, `hidden`, `sort`, `remark`) VALUES ('shrimp-s2a', '0', 're_27ay9yusbvk', '首页', 'dashboard', 'MENU', '', 'Layout', NULL, 0, 99, NULL);
INSERT INTO `auth_res` (`app_code`, `pcode`, `res_code`, `res_name`, `icon`, `res_type`, `route_path`, `component`, `button_code`, `hidden`, `sort`, `remark`) VALUES ('shrimp-s2a', 're_27ay9yusbvk', 're_27ay9yvfms4', '首页', 'dashboard', 'MENU', '/index', '/dashboard/index', NULL, 0, 99, NULL);
INSERT INTO `auth_res` (`app_code`, `pcode`, `res_code`, `res_name`, `icon`, `res_type`, `route_path`, `component`, `button_code`, `hidden`, `sort`, `remark`) VALUES ('shrimp-s2a', '0', 're_27aya049jtn', '接口管理', 'table', 'MENU', '/apimgr', 'Layout', NULL, 0, 99, NULL);
INSERT INTO `auth_res` (`app_code`, `pcode`, `res_code`, `res_name`, `icon`, `res_type`, `route_path`, `component`, `button_code`, `hidden`, `sort`, `remark`) VALUES ('shrimp-s2a', 're_27aya049jtn', 're_27aya05374p', '接口分组', 'tree-table', 'MENU', 'group', '/apimgr/group/index', NULL, 0, 99, NULL);
INSERT INTO `auth_res` (`app_code`, `pcode`, `res_code`, `res_name`, `icon`, `res_type`, `route_path`, `component`, `button_code`, `hidden`, `sort`, `remark`) VALUES ('shrimp-s2a', 're_27aya049jtn', 're_27aya0621f7', '接口定义', 'component', 'MENU', 'definition', '/apimgr/definition/index', NULL, 0, 99, NULL);
INSERT INTO `auth_res` (`app_code`, `pcode`, `res_code`, `res_name`, `icon`, `res_type`, `route_path`, `component`, `button_code`, `hidden`, `sort`, `remark`) VALUES ('shrimp-s2a', '0', 're_27b2h5t7fsm', '接口能力', 'table', 'MENU', '/usage', 'Layout', NULL, 0, 99, NULL);
INSERT INTO `auth_res` (`app_code`, `pcode`, `res_code`, `res_name`, `icon`, `res_type`, `route_path`, `component`, `button_code`, `hidden`, `sort`, `remark`) VALUES ('shrimp-s2a', 're_27b2h5t7fsm', 're_27b2h5u38f5', '报表', 'server', 'MENU', 'report', 'usage/report/index', NULL, 0, 99, NULL);

-- auth_role_res
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27ay9yusbvk');
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27ay9yvfms4');
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27aya049jtn');
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27aya05374p');
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27aya0621f7');
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27b2h5t7fsm');
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27b2h5u38f5');

-- auth_api
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrk', 'GET', '/sql2api/definition/his/detail', 'Sql2apiDefinitionHisDetail', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrm', 'GET', '/sql2api/definition/his/page', 'Sql2apiDefinitionHisPage', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrn', 'GET', '/sql2api/definition/param/list', 'Sql2apiDefinitionParamList', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrp', 'POST', '/sql2api/definition/param/create', 'Sql2apiDefinitionParamCreate', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrq', 'POST', '/sql2api/definition/param/update', 'Sql2apiDefinitionParamUpdate', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrr', 'POST', '/sql2api/definition/param/remove', 'Sql2apiDefinitionParamRemove', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrs', 'GET', '/sql2api/definition/page', 'Sql2apiDefinitionPage', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrt', 'GET', '/sql2api/definition/detail', 'Sql2apiDefinitionDetail', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyru', 'POST', '/sql2api/definition/create', 'Sql2apiDefinitionCreate', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrv', 'POST', '/sql2api/definition/update', 'Sql2apiDefinitionUpdate', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrw', 'POST', '/sql2api/definition/remove', 'Sql2apiDefinitionRemove', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyrx', 'GET', '/sql2api/group/page', 'Sql2apiGroupPage', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdyry', 'GET', '/sql2api/group/detail', 'Sql2apiGroupDetail', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdys0', 'POST', '/sql2api/group/create', 'Sql2apiGroupCreate', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdys1', 'POST', '/sql2api/group/update', 'Sql2apiGroupUpdate', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27ay9ysdys2', 'POST', '/sql2api/group/remove', 'Sql2apiGroupRemove', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27aym5nwu2s', 'GET', '/sql2api/group/options', 'Sql2apiGroupOptions', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b06nh3ksb', 'POST', '/sql2api/definition/test', 'Sql2apiDefinitionTest', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b0dxg362v', 'POST', '/sql2api/definition/param/extract', 'Sql2apiDefinitionParamExtract', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b0dxg362w', 'GET', '/sql2api/definition/result/list', 'Sql2apiDefinitionResultList', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b0dxg362x', 'POST', '/sql2api/definition/result/create', 'Sql2apiDefinitionResultCreate', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b0dxg362y', 'POST', '/sql2api/definition/result/update', 'Sql2apiDefinitionResultUpdate', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b0dxg3630', 'POST', '/sql2api/definition/result/remove', 'Sql2apiDefinitionResultRemove', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b0dxg3631', 'POST', '/sql2api/definition/result/extract', 'Sql2apiDefinitionResultExtract', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b2h5ww9ap', 'GET', '/custom/definition/info', '32. custom-report-详情', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b2h5ww9aq', 'GET', '/custom/definition/exec', '33. custom-report-执行', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b2h5ww9ar', 'POST', '/custom/definition/export', '34. custom-report-导出', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27b2h5ww9as', 'GET', '/custom/definition/options', '31. custom-report-列表', 0, 0, NULL);
INSERT INTO `auth_api` (`module`, `app_code`, `api_code`, `api_method`, `api_uri`, `api_name`, `write_flag`, `sort`, `remark`) VALUES ('s2a', 'shrimp-s2a', 'api_27brvawer6b', 'REQUEST', '/sa/**', 'SA', 0, 0, NULL);


-- auth_res_api
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya05374p', 'api_27ay9ysdyrx');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya05374p', 'api_27ay9ysdyry');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya05374p', 'api_27ay9ysdys0');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya05374p', 'api_27ay9ysdys1');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya05374p', 'api_27ay9ysdys2');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyrw');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyrv');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyru');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyrt');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyrs');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyrr');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyrq');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyrp');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyrn');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyrm');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27ay9ysdyrk');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27aym5nwu2s');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27b06nh3ksb');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27b0dxg3631');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27b0dxg3630');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27b0dxg362y');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27b0dxg362x');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27b0dxg362w');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27aya0621f7', 'api_27b0dxg362v');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27b2h5u38f5', 'api_27b2h5ww9as');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27b2h5u38f5', 'api_27b2h5ww9ar');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27b2h5u38f5', 'api_27b2h5ww9aq');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27b2h5u38f5', 'api_27b2h5ww9ap');
INSERT INTO `auth_res_api` (`app_code`, `res_code`, `api_code`) VALUES ('shrimp-s2a', 're_27ay9yusbvk', 'api_27brvawer6b');

-- auth_user_role
INSERT INTO `auth_user_role` (`tenant_code`, `app_code`, `user_code`, `role_code`) VALUES ('default', 'shrimp-s2a', 'root', 'cr_27ay9ymwauj');
INSERT INTO `auth_user_role` (`tenant_code`, `app_code`, `user_code`, `role_code`) VALUES ('default', 'shrimp-s2a', 'demo', 'cr_27ay9ymwauj');

