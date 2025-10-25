# 需要根目录运行：`docker build -t image:tag -f sql2api-starter/Dockerfile .`

FROM maven:3-eclipse-temurin-25-alpine AS builder

WORKDIR /apps

RUN apk add --no-cache git wget unzip

# 安装 shrimp-cloud
RUN git clone https://github.com/shrimp-cloud/shrimp-cloud.git
RUN cd shrimp-cloud && mvn clean -Dmaven.test.skip=true install && cd ..

# 安装 auth
RUN wget -q --no-check-certificate https://static.wkclz.com/target/auth.zip
RUN mkdir -p /root/.m2/repository/com/wkclz/
RUN unzip auth.zip -d /root/.m2/repository/com/wkclz/

COPY . .
# 若不想实时编译和获取上述两项资源，可注释之后，将相关模块发布到自建 nexus, 再启用下方的 setting 设置，自行决定仓库
# COPY sql2api-starter/settings.xml /root/.m2/settings.xml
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
