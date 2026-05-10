# 阅览阁 / guidangyun — 后端开发 Skills（Spring Boot）

> 基于本仓库 `pom.xml`、`src/main/java/com/qf/guidangyun/**` 归纳，供本人或 AI 助手对齐项目习惯时使用。

---

## 何时启用本 Skill

- 新增或修改 **REST 接口**、**鉴权**、**MySQL 数据访问**、**上传**、**阅读/书架/会员** 等业务。
- 排查小程序/前端报 **401、code≠1**、上传失败、分页数据不对等问题。

---

## 技术栈（本仓库实际使用）

| 类别 | 技术 |
|------|------|
| 语言 / 构建 | Java 8、Maven |
| 框架 | Spring Boot **2.6.13**、`spring-boot-starter-web` |
| 持久层 | **MyBatis**（`mybatis-spring-boot-starter` 2.2.2）、**MySQL**（`mysql-connector-j`） |
| 安全相关 | `spring-security-crypto`（密码等场景，按具体 Service 使用） |
| 接口文档 | **springdoc-openapi** 1.6.x（Swagger UI），Controller 上 `@Tag` / `@Operation` |
| 入口类 | `com.qf.yuelange.YuelangeApplication` |

---

## 项目结构与分层约定

- **`archive.controller.*`**：对外 HTTP；`@RestController` + `@RequestMapping("/api/archive/...")`；参数多用 `@RequestParam`，返回 **`ApiResult<T>`**。
- **`archive.service.*`**：业务编排；调用 Mapper / TokenService 等。
- **`mybatis.mapper.*` / `mybatis.entity.*`**：表映射与 SQL 接口（具体 XML 若在 resources 需一并维护）。
- **`archive.common.ApiResult`**：统一 JSON：`code === 1` 成功，`0` 失败，`401` 未登录（与小程序约定一致，见类注释）。
- **`archive.interceptor.TokenAuthInterceptor`**：Token 校验；**白名单** `PUBLIC_PATTERNS` 中的路径可匿名访问（如 `/api/archive/reading/**`）；其余需有效 Token。
- **`archive.config.*`**：Web MVC 注册拦截器、跨域或静态资源等（以 `ArchiveWebConfig` 等为准）。

新增模块时：**Controller 薄、Service 厚**；不要在 Controller 里写复杂 SQL。

---

## 必须遵守的约定

1. **统一响应**  
   - 成功：`ApiResult.ok(data)` → `code = 1`。  
   - 失败：`ApiResult.fail("msg")`；未登录：`ApiResult.unauthorized("msg")`。  
   - 管理端若需 `code=200`，使用 `ApiResult.ok200`（见 `ApiResult` 注释）。

2. **路径前缀**  
   - 归档业务多在 **`/api/archive/**`**，与前端 `gdy2/config/index.js` 中 `apiArchivePrefix: '/api/archive'` 对齐。

3. **上传**  
   - `CommonUploadController`：`POST` **`/api/common/upload`** 与 **`/api/archive/common/upload`**（`multipart/form-data`，字段名 **`file`**）；返回 `data.url`、`data.fullurl`。  
   - 需登录（Swagger `SecurityRequirement`）。

4. **个人资料更新**  
   - `ProfileController`：`POST /api/archive/profile/update`，`nickname` / `avatar` / `lang` 均为可选 `@RequestParam`；仅非空字段更新（见 `ArchiveProfileService.update`）。

5. **阅读列表分页**  
   - `ReadingController.bookList`：`category_id`、`page`、`limit`；与前端 `getBookListApi` 参数一致。

---

## 开发时常用操作

- **本地起服务**：Maven 运行 `GuidangyunApplication`，默认端口以 `application.properties` 为准（前端常配 `8080`）。
- **联调**：浏览器打开 Swagger UI（springdoc），先 **Authorize** 填 Token，再调需登录接口。
- **改拦截白名单**：谨慎修改 `TokenAuthInterceptor.PUBLIC_PATTERNS`，避免误放开敏感写接口。

---

## 自测清单（改完后建议核对）

- [ ] 新接口是否返回 `ApiResult`，且成功码为 **1**（或文档约定的 200 场景）。
- [ ] 需登录接口是否已排除在白名单之外，且 Token 能从请求中解析（与前端 `Token` / `Authorization` / query `access_token` 等一致）。
- [ ] MyBatis 方法参数、`@Param`、返回类型与表字段是否一致。
- [ ] 是否与 `gdy2/api/*.js` 路径、方法（GET/POST）、参数名一致。

---

## 参考文件（按阅读顺序）

1. `src/main/java/com/qf/guidangyun/archive/common/ApiResult.java`  
2. `src/main/java/com/qf/guidangyun/archive/interceptor/TokenAuthInterceptor.java`  
3. `src/main/java/com/qf/guidangyun/archive/controller/ReadingController.java`  
4. `src/main/java/com/qf/guidangyun/archive/controller/ProfileController.java`  
5. `src/main/java/com/qf/guidangyun/archive/controller/CommonUploadController.java`  
6. `src/main/java/com/qf/guidangyun/archive/controller/BookshelfController.java`
