CREATE TABLE `api_definition_result` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `api_code` varchar(31) CHARACTER SET utf8mb4 DEFAULT NULL COMMENT '接口编码',
  `field_type` varchar(31) CHARACTER SET utf8mb4 DEFAULT NULL COMMENT '字段类型',
  `field_code` varchar(31) CHARACTER SET utf8mb4 DEFAULT NULL COMMENT '字段编码',
  `field_name` varchar(31) CHARACTER SET utf8mb4 DEFAULT NULL COMMENT '字段名称',
  `width` int NOT NULL DEFAULT '100' COMMENT '宽度',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_by` varchar(31) CHARACTER SET utf8mb4 DEFAULT NULL COMMENT '创建人',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_by` varchar(31) CHARACTER SET utf8mb4 DEFAULT NULL COMMENT '更新人',
  `remark` varchar(255) CHARACTER SET utf8mb4 DEFAULT NULL COMMENT '备注',
  `version` int NOT NULL DEFAULT '0' COMMENT '版本号',
  `status` bigint unsigned NOT NULL DEFAULT '1' COMMENT 'status',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `api_code` (`api_code`) USING BTREE,
  KEY `field_code` (`field_code`) USING BTREE
) ENGINE=InnoDB COMMENT='接口结果';
