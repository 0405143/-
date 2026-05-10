---
name: java-backend-vben
description: Spring Boot（Java）与 Vben Admin 后端全流程规范（里程碑备份、运营级统计与多语言、管理端移动端适配、模块化交付与接口文档、自测与生产约束等）。在用户说「开始后端开发」或进行 Java/Spring Boot、REST API、JWT、Vben 管理端对接时使用本 skill。
---

# Java（Spring Boot）后端开发规范（Vben Admin）

## 触发条件

- 开发 **Java / Spring Boot** 后端 API（典型技术栈：**Spring Web + MyBatis 或 JPA + MySQL**，按需加 Redis）。
- 常见起步方式：仓库内为 **Spring Boot 单体** 或 **多模块 Maven/Gradle**；管理端若需 **Vben Admin**，在同一仓库中**独立子目录**与后端并存（见 Part 1.5）。
- 管理后台使用 **Vben Admin**（Vue3 + Ant Design Vue 等）；后端提供统一 JSON 接口，并与 Vben 的 `baseURL`、**Vite 代理**、鉴权头约定一致。
- 实现 REST API、数据访问层、**JWT（或 Session）** 认证与权限控制。
- **每完成一个模块（或一组完整业务接口）必须进行自测**：主流程、权限、参数校验、边界与异常路径；有 bug 修完再继续。
- **仅用于自测的临时文件**：验证通过后须自行删除，不提交到仓库。
- **模块交付时须提供单独接口文档**（Markdown / OpenAPI 均可），供后台联调与前端对接。
- **业务代码在可读性需要处添加注释**（类职责、公开方法、非直观分支与约定）。
- **现实约束**：敏感信息与多环境配置、库表与接口兼容、日志与排障、性能、合规等见 **Part 13**。
- **运营导向**：统计页与其它后台能力按**上线运营**标准建设，而非演示级；见 **Part 1.6**。
- **管理后台多语言**：全站 i18n，语言包可配置、可扩展；见 **Part 1.6**。
- **管理端移动端**：布局与交互需**适配手机**等窄屏；见 **Part 1.6**。
- **需求与交付节奏**：先把需求拆成模块计划，**每完成一个模块须请用户确认测试通过后再开始下一模块**；见 **Part 1.6**。
- **里程碑备份**：经确认无问题的功能/阶段须**留可找回的备份**，便于后续改坏时对照或恢复；收尾时可询问是否删除备份且**不得破坏正式工程**；见 **Part 1.7**。

---

## 强制执行：Vben 管理端与每模块可验收交付物

以下内容是对 Agent 的**硬性要求**；与 Part 1.5、Part 1.6、Part 11、Part 14 一并执行。

### Vben 管理端（默认必须交付可访问界面）

- **默认规则**：用户请求「后端开发」「Java 后台」「PC 管理端」「商城后台」等场景，且**未在同一对话中明确书面声明**「**只要纯 API、不要 PC 管理界面 / 不要 Vben**」时，Agent **必须**在本项目中 **初始化或接入 Vben Admin 子工程**（目录如 `web/`、`admin-web/`），配置开发代理与环境变量指向当前 **Spring Boot** 服务，实现**至少**：登录页、与后端 JWT（或约定鉴权方式）对齐的鉴权、本阶段已开发模块对应的菜单与页面，且**页面须能完成真实运营操作（调真实接口）**。**禁止**仅用「无筛选、无详情、无保存/审核按钮」的静态占位表格作为该模块的最终交付。**仅编写 Java 接口而不提供可在浏览器中打开验收的管理端，视为未按本 skill 完成交付。**
- **例外**：用户明确**只要开放 API**（例如仅 uni-app、无 PC 运营后台）时，可不建 Vben，但 Agent 必须在回复中**显式说明**：「按约定不搭建 Vben，仅交付 API」；并仍须交付接口文档。
- **以前版本 skill 表述偏「建议接入」易导致只写 API**：以本节为准，**默认可运营后台 = Spring Boot + 同仓 Vben**。

### 每完成一个模块时，Agent 必须给用户发信息

在「开发 + 自测 + 文档」完成后，除请用户验收功能外，**必须用列表给出**：

1. **管理后台访问地址**  
   - 本地：Vben dev 地址、登录路径、**测试账号**（若与生产分离须注明）。  
   - Hash 路由时须写清 **`/#/path`** 形式。  
2. **接口文档地址**  
   - 仓库内：`docs/api/xxx.md` 或 **Springdoc/Swagger UI** 的 `http://127.0.0.1:端口/swagger-ui.html`（或 `/swagger-ui/index.html`，依版本为准）。  
3. **后端 API 根地址**  
   - 如 `http://127.0.0.1:8080`，并说明 **context-path**（若有）与 API 前缀（如 `/api/v1`、`/api/archive`）。

**不得**只写「见文档」而不给出上述**可复制的具体路径与 URL**。

### 整个项目「后端开发」收尾阶段，Agent 必须向用户确认

- 是否已在目标环境 **执行 Flyway/Liquibase/SQL 迁移或导入脚本**；  
- 是否已正确配置 **`application.yml` / `application.properties` + 环境变量**（库名、账号密码、JWT/三方密钥、微信小程序等）；  
- 管理后台与 C 端 / 三方联调是否在实际运行环境验证通过。

### 商城 / 电商类：PC 管理端默认可运营清单

与原版 skill 一致：除非用户**书面裁剪**范围，否则须在菜单中覆盖并与后端打通（筛选、详情、提交、状态流转可点可用）——**经营概览、商品与分类、订单、用户与分销、轮播与营销、资金与售后、运营配置**等，开工前用「本期包含 / 不包含」让用户书面确认。

### 管理端性能与外网依赖（须主动排查说明）

- **常见原因**：Iconify、unpkg/jsdelivr 外链、Vben 版本更新检查、默认头像指向国外 URL。  
- **默认可做**：关闭更新检查；静态资源同域；`pnpm` 国内镜像加速**安装**。  
- **Vite 代理**：`VITE_*_PROXY_TARGET` 指向 **Spring Boot 实际端口与 context-path**；接口 404 时核对路径前缀。  
- **后端**：生产关闭敏感调试；列表分页与索引；必要时慢查询与 JVM 参数。

---

## Part 1: 技术栈与前后端分工

| 技术 | 版本（示例） | 用途 |
|------|----------------|------|
| Java | 8+ 或 17+（团队统一） | 运行语言 |
| Spring Boot | 2.7.x / 3.x（团队统一） | Web、自动配置、内嵌容器 |
| Spring Web | starter-web | REST、JSON、异常Advice |
| 持久层 | **MyBatis** 或 **Spring Data JPA** | 与 MySQL 交互 |
| MySQL | 5.7+ / 8.0+ | 数据库 |
| Redis | 可选 | 缓存、会话、限流 |
| JWT | `jjwt` / `spring-security-oauth2-resource-server` 等 | Token 认证（选型须与 Vben 拦截器一致） |
| 构建 | **Maven** 或 **Gradle** | 依赖与打包 |
| 前端 | Vben Admin | 管理端 UI；须支持运营级看板、多语言、移动端适配（Part 1.6） |

约定：分页、响应结构尽量与 Vben 表格、请求封装习惯一致（如 `pageNum` / `pageSize`、`code` / `msg` / `data`）。**业务成功码**须与前端拦截器**唯一约定**（常见 `200` 或 `0` 或 `1`，禁止混用多套无文档说明）。

---

## Part 1.5: Spring Boot 与 Vben 前端融合

### 目录原则（前后端并存）

- **分目录、分工程**：Vben 为 Node/Vite 项目，与 Java **并列**在仓库根下；**不要把** Node 工程塞进 Spring Boot 的 `src/main/resources/static` 当源码长期混编（生产可将 **Vben `dist`** 由 Nginx 托管或与网关路由分离）。

推荐根目录形态示例：

```
项目根/
├── src/main/java/                # Java 源码（分层：controller / service / mapper 或 repository）
├── src/main/resources/
│   ├── application.yml
│   └── db/migration/             # 可选：Flyway SQL
├── pom.xml 或 build.gradle.kts
├── web/                          # Vben Admin 子项目
│   ├── .env.development
│   └── vite.config.ts            # dev 代理 → http://127.0.0.1:8080
├── docs/
│   └── api/
```

### 接入时须落实的配置要点

| 项 | 说明 |
|----|------|
| API 地址 | Vben `VITE_*` 与 Spring **context-path + Controller 前缀** 一致 |
| 开发代理 | Vite `server.proxy` 转发到本机 Boot 端口 |
| CORS | `WebMvcConfigurer` 或网关统一配置，与前端 origin 白名单一致 |
| 鉴权 | `Authorization: Bearer` 与 `JwtAuthenticationFilter` / 拦截器一致；401 与前端跳转对齐 |
| 响应体 | 统一 `code` / `msg` / `data`，与 Vben axios 拦截器一致 |
| 生产部署 | Boot JAR + 静态 `dist` 分路由，或前后端分域名；须在 `docs/` 或 README 写清 |

### 技术选型说明

Vben 大版本以模板 README 为准：**Node 版本、pnpm、目录结构**不要与 Maven/Gradle 混在同一构建文件里。

---

## Part 1.6～1.7

与原版 skill 语义相同：**运营级统计与后台、i18n（Vben locales + 后端错误码/Accept-Language 二选一或组合并写进文档）、管理端移动端、逐模块交付与用户确认、里程碑备份（Git tag/分支/归档）与收尾清理原则** —— 仅将「ThinkPHP / `config/database.php`」替换为 **「Spring Boot / `application.yml` + 迁移脚本」**。

---

## Part 2: 目录结构（Spring Boot 典型分层）

```
项目根/
├── src/main/java/com/example/app/
│   ├── AppApplication.java
│   ├── config/                   # Security、CORS、OpenAPI、MyBatis 等
│   ├── common/                   # ApiResult、异常类、常量
│   ├── modules/
│   │   └── system/
│   │       ├── controller/
│   │       │   └── UserController.java
│   │       ├── service/
│   │       │   └── UserService.java
│   │       ├── mapper/           # MyBatis：UserMapper.java + XML
│   │       └── domain/           # 实体或 DTO
│   └── security/                 # JWT 过滤器、UserDetails 等（按选型）
├── src/main/resources/
│   ├── application.yml
│   └── mapper/**/*.xml
├── docs/api/
├── web/                          # Vben，可选
└── pom.xml
```

包名与模块划分按团队规范；**保持 Controller 薄、Service 承载业务规则**。

---

## Part 3: 命名规范（Java 惯例）

| 类型 | 规范 | 示例 |
|------|------|------|
| 类 / 接口 | PascalCase | `UserController`, `UserService` |
| 方法 / 变量 | camelCase | `pageUsers`, `userList` |
| 常量 | UPPER_SNAKE_CASE | `MAX_PAGE_SIZE` |
| 包 | 全小写 | `com.example.app.modules.system` |
| URL 路径 | kebab-case 或小写一致即可 | `/api/v1/users/page` |

方法语义前缀建议：`get*`、`list*`、`page*`、`create*`、`update*`、`delete*`。

---

## Part 4: RESTful API 规范

### 标准 CRUD 路径（示例）

| 操作 | 方法 | 路径 |
|------|------|------|
| 分页列表 | GET | `/api/v1/users/page` |
| 详情 | GET | `/api/v1/users/{id}` |
| 新增 | POST | `/api/v1/users` |
| 更新 | PUT | `/api/v1/users` |
| 删除 | DELETE | `/api/v1/users/{id}` |
| 批量删除 | DELETE | `/api/v1/users/batch` |
| 下拉选项 | GET | `/api/v1/users/options` |

### Controller 模板（Spring Boot）

```java
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/page")
    public ApiResult<PageData<UserVO>> page(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "20") int pageSize,
            @RequestParam(required = false) String keywords,
            @RequestParam(required = false) Integer status) {
        return ApiResult.ok(userService.pageUsers(pageNum, pageSize, keywords, status));
    }

    @GetMapping("/{id}")
    public ApiResult<UserVO> detail(@PathVariable Long id) {
        return userService.getById(id)
                .map(ApiResult::ok)
                .orElseGet(() -> ApiResult.fail("用户不存在"));
    }

    @PostMapping
    public ApiResult<Map<String, Long>> create(@Valid @RequestBody UserCreateDTO dto) {
        return ApiResult.ok(Map.of("id", userService.create(dto)));
    }

    @PutMapping
    public ApiResult<Void> update(@Valid @RequestBody UserUpdateDTO dto) {
        userService.update(dto);
        return ApiResult.ok(null);
    }

    @DeleteMapping("/{id}")
    public ApiResult<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ApiResult.ok(null);
    }
}
```

**路由顺序**：在类级别或使用 `@Order` / 明确路径，避免通配符吞掉 `/page` 等静态段（若使用单层 `@GetMapping("/{id}")` 与其它 GET 冲突，用子路径或分 Controller）。

---

## Part 5: 响应格式

与 Vben axios 拦截器**书面约定**成功码（如 `code == 200` 或 `code == 0`）。示例包装类：

```java
public class ApiResult<T> {
    private int code;
    private String msg;
    private T data;
    private long time;

    public static <T> ApiResult<T> ok(T data) {
        ApiResult<T> r = new ApiResult<>();
        r.setCode(200);
        r.setMsg("ok");
        r.setData(data);
        r.setTime(System.currentTimeMillis() / 1000);
        return r;
    }
    // fail(...) 等
}
```

分页数据建议：`data: { list, total }` 与 Vben Table 一致。

---

## Part 6: 数据访问与模型

- **MyBatis**：`Mapper` 接口 + XML 或注解；注意 `#{}` 防注入；分页用 **PageHelper** 或 **MyBatis-Plus** 或 Spring Data 的 `Pageable`（若 JPA）。  
- **JPA**：实体 `@Entity`、仓储 `JpaRepository`、乐观锁 `@Version` 按需。  
- **审计字段**：`@CreatedDate` / `@LastModifiedDate` 或表字段 `create_by` / `update_by` 在 Service 层赋值。  
- **软删除**：逻辑删除字段 + 查询默认过滤，与 ORM 插件策略一致。

---

## Part 7: 路由与安全（Spring）

- 使用 **`@RequestMapping` 层级** + 方法映射即可，无需单独「路由文件」；复杂网关可另配。  
- **Spring Security**：`SecurityFilterChain` 中配置 `authorizeHttpRequests`、**JWT Filter** 置于 `UsernamePasswordAuthenticationFilter` 之前；白名单路径 `.permitAll()`，业务接口 `.authenticated()`。  
- **CORS**：`corsConfigurationSource()` Bean 或在网关统一配置。

---

## Part 8: 认证规范（JWT 思路）

- 登录成功后签发 **Access Token**（短）+ 可选 **Refresh Token**（长），载荷含 `sub`（用户 id）、角色等。  
- 过滤器从 `Authorization: Bearer` 解析 JWT，校验签名与过期，构造 `Authentication` 放入 `SecurityContext`。  
- 与 Vben 约定：**401** 时前端清空 Token 并跳转登录页。

（具体库：`jjwt` 0.12+ 或 `spring-security-oauth2-resource-server`；算法 HS256/RS256 团队统一。）

---

## Part 9: 参数校验

使用 **Bean Validation**：`jakarta.validation` / `javax.validation` + `@Valid` + DTO 上的 `@NotBlank`、`@Size`、`@Email` 等；全局 **`@ControllerAdvice`** 将 `MethodArgumentNotValidException` 转为统一 `ApiResult`。

---

## Part 10: 模块自测与临时文件

与原版一致：每模块自测主流程、鉴权、校验、边界；**临时** `*Test.java` 若仅为一次性摸索且不应入库则删除；正式测试放在 `src/test/java` 按团队规范保留。

---

## Part 11: 接口文档

- **Springdoc OpenAPI**：Controller 上 `@Tag`、`@Operation`，暴露 Swagger UI。  
- 同时维护 **`docs/api/<模块>.md`** 便于非开发阅读也可。  
- 变更接口时**同步**更新 OpenAPI 与 Markdown。

---

## Part 12: 代码注释

与原版一致：类职责、公开方法、非直观分支、状态机与幂等说明。

---

## Part 13: 现实开发补充注意事项

与原版 skill 对齐，技术映射如下：

| 原版（PHP） | Java 侧 |
|-------------|---------|
| `composer.lock` | `pom.xml` + 可锁定版本策略；Gradle 用 lockfile 若团队要求 |
| `app_debug` | `logging.level.root`、`debug` 开关、勿在生产打印 SQL 明文密码 |
| mass assignment | DTO 投影，**禁止**直接用 `Map` 绑定实体写库而不白名单字段 |
| TP 中间件 | `Filter` / `HandlerInterceptor` / Security Filter Chain |

其余：**密钥不进库、最小权限、SQL 注入防护、日志脱敏、限流、个人信息合规、N+1 与索引** —— 与原版 Part 13 要求等价。

---

## Part 14: 代码质量检查清单

- [ ] 该模块已完成自测（主流程、鉴权、校验、主要边界）
- [ ] 无仅用于调试的临时文件残留（或已迁入 `src/test/java`）
- [ ] 已编写/更新 `docs/api/` 或 Springdoc 注解与示例一致
- [ ] 类与关键方法已补充必要注释
- [ ] REST 路径与 Vben 菜单、路由一致
- [ ] 统一 JSON 响应格式，**成功码与前端拦截器一致**
- [ ] 分页字段与 Vben 约定一致（`pageNum` / `pageSize`、`list` / `total`）
- [ ] 使用 Bean Validation；复杂规则在 Service 显式校验
- [ ] Security 白名单与 JWT 过滤器顺序正确
- [ ] 配置使用 `application-*.yml` / 环境变量，**无硬编码密钥**
- [ ] Service 与 Mapper 分层清晰，复杂 SQL 有注释或文档
- [ ] **Vben 与 Spring Boot 已对齐**：代理、鉴权头、成功码可联调
- [ ] **Part 13** 已按项目核对
- [ ] 列表查询无明显 N+1；主要条件有索引认知
- [ ] **运营级 / 多语言 / 移动端 / 逐模块确认 / 里程碑备份** —— 与 Part 1.6、1.7 要求一致

---

## 修订说明

- 本文件由 **ThinkPHP 5.1 + Vben** 版 `SKILL.md` 迁移为 **Java Spring Boot + Vben** 版；流程与交付标准保持一致，实现细节改为 Java 生态常用做法。  
- 若项目已存在统一 `ApiResult`（例如 `code === 1` 供小程序、**另设** `code === 200` 供 Vben），须在 **Part 1 与 Part 5** 中单独写明双前端约定，避免混用未说明。
