# 构建
FROM node:22-alpine AS builder
WORKDIR /apps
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

COPY --from=builder /apps/dist /usr/share/nginx/html
COPY ./nginx.conf /etc/nginx/nginx.conf

CMD ["nginx", "-g", "daemon off;"]
