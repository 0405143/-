-- =============================================================================
-- 阅览阁 archive 模块 — 与当前 Java 内存模型对齐的 MySQL 8 表结构
-- 库名与 application.properties 中 spring.datasource.url 一致（默认 yuelange）
-- 字符集：utf8mb4（支持 emoji、生僻字）
-- =============================================================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- -----------------------------------------------------------------------------
-- 用户（对应 ArchiveUser + 微信 openid / 账号密码登录）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_user` (
  `id`              BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键用户ID',
  `openid`          VARCHAR(64)  NULL DEFAULT NULL COMMENT '微信小程序 openid，NULL 表示非微信渠道',
  `unionid`         VARCHAR(64)  NULL DEFAULT NULL COMMENT '微信 unionid',
  `nickname`        VARCHAR(128) NOT NULL DEFAULT '' COMMENT '昵称',
  `avatar`          VARCHAR(512) NOT NULL DEFAULT '' COMMENT '头像 URL',
  `lang`            VARCHAR(16)  NOT NULL DEFAULT 'zh' COMMENT '偏好语言',
  `vip_expire_time` BIGINT UNSIGNED NOT NULL DEFAULT 0 COMMENT 'VIP 到期 Unix 秒，与 ArchiveUser.vipExpireTime 一致',
  `login_account`   VARCHAR(64)  NULL DEFAULT NULL COMMENT '账号密码登录账号（passport）',
  `password_hash`   VARCHAR(128) NOT NULL DEFAULT '' COMMENT 'BCrypt 密码摘要，微信用户为空串',
  `status`          TINYINT      NOT NULL DEFAULT 1 COMMENT '1正常 0禁用',
  `create_time`     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time`     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_arc_user_openid` (`openid`),
  UNIQUE KEY `uk_arc_user_login_account` (`login_account`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户';

-- -----------------------------------------------------------------------------
-- 登录 Token（对应 TokenService tokenToUserId；可一对多 token 同用户多端）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_user_token` (
  `token`       VARCHAR(64)  NOT NULL COMMENT 'UUID 去横线 32 位或自定义',
  `user_id`     BIGINT UNSIGNED NOT NULL,
  `expire_time` BIGINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '0 表示不过期（与当前内存版一致时可填0）',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`token`),
  KEY `idx_arc_user_token_uid` (`user_id`),
  CONSTRAINT `fk_arc_user_token_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户会话Token';

-- -----------------------------------------------------------------------------
-- 图书分类（对应 categories 列表项）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_book_category` (
  `id`          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `name`        VARCHAR(128) NOT NULL DEFAULT '',
  `image`       VARCHAR(512) NOT NULL DEFAULT '' COMMENT '分类图',
  `banner`      VARCHAR(512) NOT NULL DEFAULT '' COMMENT '预留',
  `sort`        INT NOT NULL DEFAULT 0,
  `status`      TINYINT NOT NULL DEFAULT 1,
  `pid`         BIGINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '父分类ID，0表示顶级',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_arc_book_category_pid` (`pid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='书籍分类';

-- -----------------------------------------------------------------------------
-- 图书主表（对应 BookDef）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_book` (
  `id`                 BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `category_id`        BIGINT UNSIGNED NOT NULL DEFAULT 0,
  `title`              VARCHAR(256) NOT NULL DEFAULT '',
  `display_title`      VARCHAR(256) NOT NULL DEFAULT '',
  `intro`              TEXT COMMENT '简介',
  `display_intro`      TEXT,
  `cover`              VARCHAR(512) NOT NULL DEFAULT '' COMMENT '封面相对或绝对 URL',
  `price`              DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '售价；前端可能格式化为字符串展示',
  `read_count`         INT UNSIGNED NOT NULL DEFAULT 0,
  `author`             VARCHAR(128) NOT NULL DEFAULT '',
  `total_pages`        INT UNSIGNED NOT NULL DEFAULT 0,
  `max_readable_page`  INT UNSIGNED NOT NULL DEFAULT 0 COMMENT '未购买/非VIP时最多可读页数',
  `can_read_full`      TINYINT(1) NOT NULL DEFAULT 0 COMMENT '1 全员可读全书',
  `status`             TINYINT NOT NULL DEFAULT 1 COMMENT '1上架',
  `create_time`        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time`        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_arc_book_category` (`category_id`),
  CONSTRAINT `fk_arc_book_category` FOREIGN KEY (`category_id`) REFERENCES `arc_book_category` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='书籍';

-- -----------------------------------------------------------------------------
-- 图书分页（对应 BookPageDef 列表）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_book_page` (
  `id`       BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `book_id`  BIGINT UNSIGNED NOT NULL,
  `page_no`  INT UNSIGNED NOT NULL COMMENT '从 1 开始',
  `image`    VARCHAR(512) NOT NULL DEFAULT '',
  `audio`    VARCHAR(512) NOT NULL DEFAULT '',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_arc_book_page` (`book_id`, `page_no`),
  CONSTRAINT `fk_arc_book_page_book` FOREIGN KEY (`book_id`) REFERENCES `arc_book` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='书籍分页资源';

-- -----------------------------------------------------------------------------
-- 首页轮播（对应 banners）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_reading_banner` (
  `id`       BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `image`    VARCHAR(512) NOT NULL DEFAULT '',
  `book_id`  BIGINT UNSIGNED NOT NULL DEFAULT 0,
  `sort`     INT NOT NULL DEFAULT 0,
  `status`   TINYINT NOT NULL DEFAULT 1,
  PRIMARY KEY (`id`),
  KEY `idx_arc_banner_book` (`book_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='阅读首页轮播';

-- -----------------------------------------------------------------------------
-- VIP 套餐（对应 vipPackages；days / months 二选一由业务解释）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_vip_package` (
  `id`          INT UNSIGNED NOT NULL AUTO_INCREMENT,
  `name`        VARCHAR(128) NOT NULL DEFAULT '',
  `price`       DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  `days`        INT UNSIGNED NOT NULL DEFAULT 0 COMMENT '直接赠送天数',
  `months`      INT UNSIGNED NOT NULL DEFAULT 0 COMMENT '若 days=0 可用 months*30',
  `sort`        INT NOT NULL DEFAULT 0,
  `status`      TINYINT NOT NULL DEFAULT 1,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='VIP套餐';

-- -----------------------------------------------------------------------------
-- VIP 订单（对应 createVipOrder）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_order_vip` (
  `id`           BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `order_no`     VARCHAR(64)  NOT NULL COMMENT '业务单号',
  `user_id`      BIGINT UNSIGNED NOT NULL,
  `package_id`   INT UNSIGNED NOT NULL,
  `days_granted` INT UNSIGNED NOT NULL DEFAULT 0 COMMENT '实际延长会员天数',
  `amount`       DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  `pay_status`   TINYINT NOT NULL DEFAULT 0 COMMENT '0待支付 1已支付 2关闭',
  `pay_time`     DATETIME NULL,
  `create_time`  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_arc_order_vip_no` (`order_no`),
  KEY `idx_arc_order_vip_user` (`user_id`),
  CONSTRAINT `fk_arc_order_vip_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='VIP订单';

-- -----------------------------------------------------------------------------
-- 单本购书订单（对应 createBookOrder；已支付即拥有阅读权益）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_order_book` (
  `id`          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `order_no`    VARCHAR(64)  NOT NULL,
  `user_id`     BIGINT UNSIGNED NOT NULL,
  `book_id`     BIGINT UNSIGNED NOT NULL,
  `amount`      DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  `pay_status`  TINYINT NOT NULL DEFAULT 0 COMMENT '0待支付 1已支付',
  `pay_time`    DATETIME NULL,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_arc_order_book_no` (`order_no`),
  KEY `idx_arc_order_book_user_book` (`user_id`, `book_id`),
  CONSTRAINT `fk_arc_order_book_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`),
  CONSTRAINT `fk_arc_order_book_book` FOREIGN KEY (`book_id`) REFERENCES `arc_book` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='单本购书订单';

-- -----------------------------------------------------------------------------
-- 书架 + 阅读进度（对应 bookshelf + bookshelfProgress）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_user_bookshelf` (
  `user_id`    BIGINT UNSIGNED NOT NULL,
  `book_id`    BIGINT UNSIGNED NOT NULL,
  `last_page`  INT UNSIGNED NOT NULL DEFAULT 1 COMMENT '最近阅读页码',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`, `book_id`),
  CONSTRAINT `fk_arc_shelf_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_arc_shelf_book` FOREIGN KEY (`book_id`) REFERENCES `arc_book` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户书架与进度';

-- -----------------------------------------------------------------------------
-- 收藏（对应 favorites）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_user_favorite` (
  `user_id`     BIGINT UNSIGNED NOT NULL,
  `book_id`     BIGINT UNSIGNED NOT NULL,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`, `book_id`),
  CONSTRAINT `fk_arc_fav_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_arc_fav_book` FOREIGN KEY (`book_id`) REFERENCES `arc_book` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户收藏';

-- -----------------------------------------------------------------------------
-- 搜索历史（对应 searchHistory，最多约 30 条由应用层裁剪）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_user_search_history` (
  `id`          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `user_id`     BIGINT UNSIGNED NOT NULL,
  `keyword`     VARCHAR(256) NOT NULL DEFAULT '',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_arc_search_user_time` (`user_id`, `create_time`),
  CONSTRAINT `fk_arc_search_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户搜索历史';

-- -----------------------------------------------------------------------------
-- 企业（对应 enterprises）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_enterprise` (
  `id`          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `name`        VARCHAR(256) NOT NULL DEFAULT '',
  `description` VARCHAR(1024) NOT NULL DEFAULT '' COMMENT '对应代码里 desc',
  `status`      TINYINT NOT NULL DEFAULT 1,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='企业';

-- -----------------------------------------------------------------------------
-- 企业申请（对应 enterpriseApply）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_enterprise_apply` (
  `id`             BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `user_id`        BIGINT UNSIGNED NOT NULL,
  `enterprise_id`  BIGINT UNSIGNED NOT NULL,
  `realname`       VARCHAR(64)  NOT NULL DEFAULT '',
  `mobile`         VARCHAR(32)  NOT NULL DEFAULT '',
  `position`       VARCHAR(64)  NOT NULL DEFAULT '',
  `status`         TINYINT NOT NULL DEFAULT 0 COMMENT '0待审 1通过 2拒绝（扩展）',
  `create_time`    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time`    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_arc_ent_apply_user` (`user_id`),
  KEY `idx_arc_ent_apply_ent` (`enterprise_id`),
  CONSTRAINT `fk_arc_ent_apply_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_arc_ent_apply_ent` FOREIGN KEY (`enterprise_id`) REFERENCES `arc_enterprise` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='企业员工申请';

-- -----------------------------------------------------------------------------
-- 企业绑定书籍（对应 enterprise book binding）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_enterprise_book` (
  `id`            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `enterprise_id` BIGINT UNSIGNED NOT NULL,
  `book_id`       BIGINT UNSIGNED NOT NULL,
  `create_time`   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_arc_ent_book` (`enterprise_id`, `book_id`),
  KEY `idx_arc_ent_book_book` (`book_id`),
  CONSTRAINT `fk_arc_ent_book_ent` FOREIGN KEY (`enterprise_id`) REFERENCES `arc_enterprise` (`id`) ON DELETE CASCADE,
  CONSTRAINT `fk_arc_ent_book_book` FOREIGN KEY (`book_id`) REFERENCES `arc_book` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='企业绑定书籍';

-- -----------------------------------------------------------------------------
-- CMS 单页（对应 cmsPages map）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_cms_page` (
  `page_key`    VARCHAR(64)  NOT NULL COMMENT '如 about',
  `title`       VARCHAR(256) NOT NULL DEFAULT '',
  `content_html` MEDIUMTEXT COMMENT 'HTML 正文',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`page_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='CMS静态页';

-- -----------------------------------------------------------------------------
-- 意见反馈（对应 feedback submit）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_feedback` (
  `id`          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `user_id`     BIGINT UNSIGNED NULL COMMENT '可匿名时为空',
  `content`     TEXT NOT NULL,
  `images`      VARCHAR(2048) NOT NULL DEFAULT '' COMMENT '多图 URL 逗号分隔或 JSON',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_arc_feedback_user` (`user_id`),
  CONSTRAINT `fk_arc_feedback_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='意见反馈';

-- -----------------------------------------------------------------------------
-- 上传文件记录（可选：对应 CommonUpload 落盘文件审计）
-- -----------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS `arc_upload_file` (
  `id`           BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `user_id`      BIGINT UNSIGNED NULL,
  `original_name` VARCHAR(512) NOT NULL DEFAULT '',
  `stored_path`  VARCHAR(512) NOT NULL DEFAULT '' COMMENT '相对站点或磁盘路径',
  `mime_type`    VARCHAR(128) NOT NULL DEFAULT '',
  `size_bytes`   BIGINT UNSIGNED NOT NULL DEFAULT 0,
  `create_time`  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_arc_upload_user` (`user_id`),
  CONSTRAINT `fk_arc_upload_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='上传文件记录';

SET FOREIGN_KEY_CHECKS = 1;

-- =============================================================================
-- 说明
-- 1) 当前 Java 演示版用内存 Map；落库后「是否已购本书」建议以 arc_order_book.pay_status=1 为准，
--    或与 arc_user 扩展字段同步（二选一，避免重复源）。
-- 2) openid / login_account 已设计为 NULL + UNIQUE（MySQL 允许多个 NULL，互不冲突）。
-- 3) 种子数据可按 ArchiveDataStore.seed() 自行 INSERT。
-- =============================================================================


CREATE TABLE IF NOT EXISTS `arc_enterprise_book` (
                                                     `id`            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
                                                     `enterprise_id` BIGINT UNSIGNED NOT NULL,
                                                     `book_id`       BIGINT UNSIGNED NOT NULL,
                                                     `create_time`   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                                     PRIMARY KEY (`id`),
    UNIQUE KEY `uk_arc_ent_book` (`enterprise_id`, `book_id`),
    KEY `idx_arc_ent_book_book` (`book_id`)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='企业绑定书籍';