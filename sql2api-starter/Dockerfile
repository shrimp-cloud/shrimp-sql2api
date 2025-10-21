# 需要根目录运行：`docker build -t image:tag -f sql2api-starter/Dockerfile .`

FROM maven:3-eclipse-temurin-25-alpine AS builder

WORKDIR /apps
COPY . .
# 注意更换为自己私有仓库的 settings.xml
COPY sql2api-starter/settings.xml /root/.m2/settings.xml
RUN mvn clean -Dmaven.test.skip=true -pl sql2api-starter -am package


# 基础镜像使用java
# FROM registry.cn-shenzhen.aliyuncs.com/shrimp-base/rockylinux9_jdk25:latest AS runner
FROM eclipse-temurin:25-jdk-alpine AS runner

# 作者
MAINTAINER wangkc <wkclz@qq.com>

# 工作目录
WORKDIR /apps

# VOLUME 指定了临时文件目录为/tmp。
# 其效果是在主机 /var/lib/docker 目录下创建了一个临时文件，并链接到容器的/tmp
VOLUME /tmp

# 将jar包添加到容器中并更名为app.jar
COPY --from=builder /apps/sql2api-starter/target/*.jar app.jar


# 运行jar包
# ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom","-jar","./app.jar",'--spring.profiles.active=sit']
CMD java -server ${JVM_OPTIONS} -jar app.jar
