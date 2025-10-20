# 构建
FROM node:22-alpine AS builder
WORKDIR /apps
# vitepress 将使用 git 获取最后更新时间以生成文档
RUN apk add --no-cache git
# 使用 corepack 启用 yarn
RUN corepack enable
COPY . .
RUN yarn install
RUN yarn build

# 运行
FROM nginx:alpine AS runner
MAINTAINER shrimp <shrimp@wkclz.com>
WORKDIR /apps/logs

# 时区
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/${TZ} /etc/localtime && echo ${TZ} > /etc/timezone

COPY --from=builder /apps/docs/.vitepress/dist /usr/share/nginx/html
COPY ./nginx.conf /etc/nginx/nginx.conf

CMD ["nginx", "-g", "daemon off;"]
