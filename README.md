# 阅览阁（YueLangGe）

阅览阁是一个「小程序阅读端 + 管理后台 + Spring Boot 后端 + Swagger 接口文档」的完整项目，支持图书阅读、书架、收藏、搜索、VIP 套餐、企业申请、反馈提交，以及管理端内容维护（图书/分类/轮播/套餐/企业/用户等）。

---

## 1. 项目定位

- 小程序端（`ylg`）：面向用户的阅读业务
- 管理后台（`admin-web`）：面向运营与管理人员
- 后端（根目录 Spring Boot）：统一 API、鉴权、上传、业务逻辑
- 接口文档（Swagger / OpenAPI）：在线浏览 + Try it out 调试

---

## 2. 技术栈

### 后端

- Java 8
- Spring Boot 2.6.13
- MyBatis
- MySQL 8
- springdoc-openapi 1.6.15（Swagger UI）

### 管理后台（`admin-web`）

- Vue 3 + Vite
- Vue Router
- Pinia
- Element Plus
- Axios

### 小程序端（`ylg`）

- uni-app + Vue 3
- @tdesign/uniapp + uni-ui

---

## 3. 目录结构

```text
yuelange/
├─ src/main/java/                  # Spring Boot 后端源码
├─ src/main/resources/
│  ├─ application.properties       # 后端核心配置
│  └─ db/                          # MySQL 建表/种子数据脚本
├─ admin-web/                      # Vue3 管理后台
├─ ylg/                           # uni-app 小程序端
├─ docs/                           # 项目技能文档/说明文档
├─ pom.xml                         # 后端 Maven 配置
└─ README.md
```

---

## 4. 环境要求

- JDK 8（项目按 Java 8 编译）
- Maven 3.6+
- MySQL 8.x
- Node.js 18+（建议）
- npm 9+
- HBuilderX（小程序开发推荐）

---

## 5. 数据库初始化

1. 创建数据库（默认名）：`yuelange`
2. 执行表结构脚本：
   - `src/main/resources/db/yuelange_archive_mysql8.sql`
3. （可选）执行演示数据脚本：
   - `src/main/resources/db/yuelange_archive_seed.sql`

> 演示账号（执行 seed 后）：`demo / 123456`

---

## 6. 后端启动（Spring Boot）

### 6.1 配置数据源

编辑 `src/main/resources/application.properties`：

- `spring.datasource.url`
- `spring.datasource.username`
- `spring.datasource.password`

### 6.2 启动命令

在项目根目录执行：

```bash
mvn spring-boot:run
```

默认端口：`8080`

### 6.3 本地免登录调试（可选）

```bash
mvn spring-boot:run -D"spring-boot.run.profiles=dev"
```

`dev` 配置在 `src/main/resources/application-dev.properties`，用于本地 Swagger 快速调试（请勿用于生产环境）。

---

## 7. 接口文档（Swagger）

后端启动后可访问：

- Swagger UI：`http://localhost:8080/swagger-ui/index.html`
- 兼容入口：`http://localhost:8080/swagger-ui.html`
- OpenAPI JSON：`http://localhost:8080/v3/api-docs`

当前文档标题：**阅览阁 API**。

---

## 8. 管理后台启动（admin-web）

进入目录：`admin-web`

```bash
npm install
npm run dev
```

默认访问：`http://localhost:5173`

开发代理已在 `admin-web/vite.config.js` 配置：

- `/api` -> `http://127.0.0.1:8080`
- `/uploads` -> `http://127.0.0.1:8080`

> 说明：请先确保后端服务已启动。

---

## 9. 小程序端启动（ylg）

推荐方式：HBuilderX 打开 `ylg` 目录，运行到微信开发者工具。

### 9.1 后端地址配置

编辑：`gdy2/config/index.js`

- `baseURL`：本地可用 `http://localhost:8080`
- 真机联调建议改为同网段 IP，如 `http://192.168.x.x:8080`

### 9.2 小程序端重要约定

- 业务接口前缀：`apiArchivePrefix: '/api/archive'`
- 上传接口：`uploadApiPath: '/api/common/upload'`
- Token 头由 `ylg/utils/request.js` 统一处理

---

## 10. 前后端联调建议流程

1. 启动 MySQL 并导入 SQL
2. 启动后端（`8080`）
3. 打开 Swagger 自检核心接口
4. 启动 `admin-web`（`5173`）验证管理端功能
5. 启动 `ylg`（HBuilderX）验证小程序流程

建议优先验证以下链路：

- 登录 -> Token
- 阅读首页/列表/详情
- 书架/收藏
- VIP 下单与订单列表
- 反馈提交（含上传）
- 管理端增删改查（图书、分类、轮播、套餐、企业）

---

## 11. 常见问题

### Q1：Swagger 页面显示不是“阅览阁 API”

- 旧后端进程未重启
- 浏览器缓存未刷新
- 端口访问到别的实例

### Q2：`ERR_CONNECTION_REFUSED`

- 后端未启动
- 启动端口不是 `8080`
- 端口被占用

### Q3：接口 401 / 缺少 Token

- 未登录或 Token 失效
- Swagger 未点击 Authorize 填 Token
- 非公开接口被拦截（见 `TokenAuthInterceptor`）

### Q4：小程序真机请求失败

- `baseURL` 使用了 `localhost`（手机端不可用）
- 未配置微信开发者工具合法域名
- 手机与电脑不在同一网段

---

## 12. License

本项目用于学习与内部演示，请按团队规范使用与分发。
