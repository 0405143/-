# 阅览阁 / gdy2 — 前端开发 Skills（UniApp）

> 基于本仓库 `gdy2/` 归纳：uni-app + Vue 3 + 自封装请求 + TDesign，目标端含**微信小程序**。

---

## 何时启用本 Skill

- 新增页面、tab、路由，或改 **列表 / 分页 / 下拉刷新 / 自定义导航**。
- 对接 **`/api/archive/**`** 接口、处理 **Token**、**上传图片**、**个人资料**。
- 排查真机 **域名不合法**、**GET 带 Token 失败**、图片不显示等问题。

---

## 技术栈（本仓库实际使用）

| 类别 | 技术 |
|------|------|
| 框架 | **uni-app**（`pages.json`、`manifest.json`） |
| UI 框架 | **Vue 3**，页面多用 **`<script setup>`** |
| 组件库 | **@tdesign/uniapp**（如 Search）；**uni-ui**（`easycom` + `uni_modules`） |
| 样式 | **SCSS**、`scoped`、**rpx** |
| 语言 | JavaScript（ES 模块 `import`/`export`） |

---

## 项目结构与约定

| 路径 | 用途 |
|------|------|
| `gdy2/pages/**` | 页面（每个页面需在 **`pages.json`** 注册） |
| `gdy2/components/**` | 复用组件（如 `navbar`、`booklist`、`book-pager`） |
| `gdy2/api/**` | 按业务拆分的接口函数（内部用 `utils/request`） |
| `gdy2/utils/request.js` | `uni.request` 封装；**请求/响应拦截**；业务 `code` 判断 |
| `gdy2/utils/auth.js` | Token 读写，与 request 配合 |
| `gdy2/utils/uploadArchive.js` | **`uni.uploadFile`** 上传至 `config.baseURL + config.uploadApiPath` |
| `gdy2/utils/bookMap.js` | 书籍/封面等字段映射、补全媒体 URL |
| `gdy2/config/index.js` | **`baseURL`**、**`apiArchivePrefix`**（默认 `/api/archive`）、**`pageSize`**、语言、阅读接口开关等 |

---

## 必须遵守的约定

1. **业务成功判断**  
   与后端一致：接口返回体 **`code === 1`** 表示成功（见 `utils/request.js` 与后端 `ApiResult`）。

2. **接口地址拼接**  
   `完整 URL = config.baseURL + apiArchivePrefix + 子路径`（如 `reading.js` 中 `${P}/reading/bookList`）。

3. **Token 传递**  
   `request.js` 会设置多种 Header，并在 **GET** 请求把 `access_token` 写入 query，以兼容小程序环境；**不要**重复造多套互斥的 Token 头逻辑。

4. **分页**  
   - 列表页：使用 **`config.pageSize`** 与后端 `limit` 一致；总条数来自接口 `total`（或前端兜底逻辑）。  
   - 书架等全量数据：可对筛选结果 **前端 slice** 分页（与 `book-pager` 配合）。

5. **头像 / 图片上传**  
   选图得到的是**本地临时路径**，不可直接当持久化 `avatar` 提交；已登录时应先 **`uploadArchiveImage`**，再保存返回的 **http(s) URL**（见 `pages/user/edit.vue` 与 `utils/uploadArchive.js`）。

6. **条件编译**  
   涉及导航栏高度、胶囊按钮等，注意 `// #ifdef MP-WEIXIN` 等分支与真机差异。

---

## 开发时常用 API

- 路由：`uni.navigateTo`、`uni.switchTab`、`uni.navigateBack`  
- 存储：`uni.setStorageSync` / `uni.getStorageSync`（与 `config.storageKeys` 等配合）  
- 布局：`scroll-view`、高度用 `getSystemInfoSync` 计算时注意 **`min-height: 0`** 与 flex 嵌套

---

## 自测清单（改完后建议核对）

- [ ] 新页面是否已在 **`pages.json`** 注册，路径大小写一致。  
- [ ] `config.baseURL` 是否与当前后端一致；小程序是否配置 **request / uploadFile 合法域名**。  
- [ ] 需登录接口是否在页面 `onShow`/`onLoad` 中处理无 Token 的降级或跳转登录。  
- [ ] 列表分页参数名是否为 `page` / `limit` / `category_id` 等与后端一致。  
- [ ] 上传是否使用 **`uploadArchiveImage`** 且用户已登录（有 Token）。

---

## 参考文件（按阅读顺序）

1. `gdy2/config/index.js`  
2. `gdy2/utils/request.js`  
3. `gdy2/utils/auth.js`  
4. `gdy2/api/reading.js`、`gdy2/api/profile.js`  
5. `gdy2/utils/uploadArchive.js`、`gdy2/utils/bookMap.js`  
6. `gdy2/pages/index/index.vue`（轮播 + 列表 + 刷新 + 分页）  
7. `gdy2/docs/阅览阁小程序-页面所需接口文档.md`（若与代码不一致，以实际接口为准）
