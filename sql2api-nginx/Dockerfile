FROM nginx:alpine AS runner
MAINTAINER shrimp <shrimp@wkclz.com>
WORKDIR /apps/logs

# 时区
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/${TZ} /etc/localtime && echo ${TZ} > /etc/timezone

COPY ./nginx.conf /etc/nginx/nginx.conf

CMD ["nginx", "-g", "daemon off;"]
