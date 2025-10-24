
-- auth_app
INSERT INTO `auth_app` (`app_code`, `app_name`, `domain`, `auth_type`, `icon`, `login_bgp`, `sort`, `remark`) VALUES ('shrimp-s2a', '数据接口', 'https://admin.sqlapis.com', 'TOKEN_API_BUTTON', NULL, NULL, 11, 'sql 2 api');

-- auth_tenant
INSERT INTO `auth_tenant` (`tenant_code`, `tenant_name`, `address_name`, `address_code`, `type`, `domain`, `domains`, `admin_domain`, `enable_flag`, `enable_begin`, `enable_end`, `sort`, `remark`) VALUES ('default', '默认租户', '桂林 ', 4503, 'CCC', 'www.apisqls.com', 'www.apisqls.com', 'admin.apisqls.com', 1, '2022-10-05 13:19:26', '2099-12-31 23:59:59', 1, '备注备注');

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

-- auth_role_res
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27ay9yusbvk');
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27ay9yvfms4');
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27aya049jtn');
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27aya05374p');
INSERT INTO `auth_role_res` (`app_code`, `role_code`, `res_code`) VALUES ('shrimp-s2a', 'cr_27ay9ymwauj', 're_27aya0621f7');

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

-- auth_department
INSERT INTO `auth_department` (`tenant_code`, `pcode`, `dept_code`, `dept_name`, `dept_email`, `dept_leader`, `enable_status`, `sort`, `remark`) VALUES ('default', '0', 'dept_24f3t9s2wss', '虾米工作室', NULL, NULL, 1, 99, NULL);

-- auth_user
INSERT INTO `auth_user` (`user_code`, `username`, `nickname`, `dept_code`, `gender`, `birthday`, `avatar`, `user_status`, `sort`, `remark`) VALUES ('root', 'root', 'ROOT', 'dept_24f3t9t38xt', 2, '2011-01-01 00:00:00', 'https://com-wkclz-static.oss-cn-shenzhen.aliyuncs.com/images/avatar.jpg', 1, 0, NULL);
INSERT INTO `auth_user` (`user_code`, `username`, `nickname`, `dept_code`, `gender`, `birthday`, `avatar`, `user_status`, `sort`, `remark`) VALUES ('demo', 'demo', '演示账户', 'dept_24f3t9tw71c', 0, '2024-09-11 00:00:00', 'https://com-wkclz-static.oss-cn-shenzhen.aliyuncs.com/images/avatar.jpg', 1, 0, NULL);

-- auth_user_auth
INSERT INTO `auth_user_auth` (`user_code`, `username`, `mobile`, `email`, `password`, `salt`, `login_times`, `last_login_time`, `last_login_ip`, `last_failed_time`, `last_failed_ip`, `remark`) VALUES ('root', 'root', '13838383388', 'root@qq.com', 'aEA6ytsePzOR6QGXUfscWQ==', '340e3587d1e6221d992a7efe5cb9b298', 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `auth_user_auth` (`user_code`, `username`, `mobile`, `email`, `password`, `salt`, `login_times`, `last_login_time`, `last_login_ip`, `last_failed_time`, `last_failed_ip`, `remark`) VALUES ('demo', 'demo', NULL, NULL, 'rm3dU/n61H6DNsIHZpN3NA==', '002a487d5cf5346e258c534db515131c', 0, NULL, NULL, NULL, NULL, NULL);

-- auth_user_role
INSERT INTO `auth_user_role` (`tenant_code`, `app_code`, `user_code`, `role_code`) VALUES ('default', 'shrimp-s2a', 'root', 'cr_27ay9ymwauj');
INSERT INTO `auth_user_role` (`tenant_code`, `app_code`, `user_code`, `role_code`) VALUES ('default', 'shrimp-s2a', 'demo', 'cr_27ay9ymwauj');

