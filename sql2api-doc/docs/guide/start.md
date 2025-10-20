# 快速开始



## 公共依赖

- [shrimp-cloud](https://github.com/shrimp-cloud/shrimp-cloud) 作为框架被引入到了本系统中。可以让历史，或将来的各系统/组件演变为同一生态。
- 您需要拉取 [shrimp-cloud](https://github.com/shrimp-cloud/shrimp-cloud) 的代码，install 到本地，或 deploy 到自己的仓库中，后续过程才能顺利完成。

```shell
git clone https://github.com/shrimp-cloud/shrimp-cloud.git
cd shrimp-cloud
mvn clean install
```



## 模块清单

| 模块名             | 功能     | 说明                                                  |
|-----------------|--------|-----------------------------------------------------|
| sql2api-engine  | 引擎核心   | 此模块作为 Jar 包，被主应用依赖。依赖后，可使用已经定义好的 API 接口。但不包含接口管理等功能 |
| sql2api-manager | 接口管理   | 此模块作为 Jar 包，被主应用依赖。依赖后，可使用接口管理的全部功能。此模块无法单独启动       |
| sql2api-starter | 管理端启动器 | 此模块包含启动类，可独立打包和启动。可启动为独立的管理端，再将维护好的 API 供给其他系统使用    |
| sql2api-ui      | 管理端页面  | 管理端 UI 界面。提供独立打包，也提供合并到  starter 打包的能力              |
| sql2api-doc     | 文档     | 当前文档的源码                                             |

> 为更快的让您体验本系统，本文将使用合并打包和启动的方式，简述本系统的部署和使用过程

