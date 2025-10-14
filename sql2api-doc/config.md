# 配置项

## 配置清单

| 配置 key                          | 含义           | 类型      | 必需 | 默认值      | 可选     | 备注           |
|---------------------------------|--------------|---------|----|----------|--------|--------------|
| sql2api.auto-create-table       | 是否自动创建表      | Integer | 否  | 1        | 0 or 1 | 生产环境建议手动提前创建 |
| sql2api.auto-insert-data        | 新表是否自动插入示例数据 | Integer | 否  | 1        | 0 or 1 | 生产环境建议手动提前插入 |
| sql2api.auto-exec-add-column    | 是否自动添加新字段    | Integer | 否  | 0        | 0 or 1 | 生产环境建议手动提前添加 |
| sql2api.auto-exec-modify-column | 是否自动修改字段     | Integer | 否  | 0        | 0 or 1 | 生产环境建议手动提前修改 |
| sql2api.auto-exec-drop-column   | 是否自动移除字段     | Integer | 否  | 0        | 0 or 1 | 生产环境建议手动提前移除 |
| sql2api.auto-exec-add-index     | 是否自动添加新索引    | Integer | 否  | 0        | 0 or 1 | 生产环境建议手动提前添加 |
| sql2api.auto-exec-drop-index    | 是否自动移除旧索引    | Integer | 否  | 0        | 0 or 1 | 生产环境建议手动提前移除 |
| sql2api.rest-prefix             | 管理端接口前缀      | String  | 否  | /sql2api | /      | rest 前缀，上下文  |



