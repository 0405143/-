-- =============================================================================
-- 阅览阁演示种子数据（在已执行 yuelange_archive_mysql8.sql 后运行）
-- 可重复执行：分类/书/套餐等使用 INSERT IGNORE；分页可先删后插
-- Windows 导入本文件请使用 cmd 重定向：mysql ... guidangyun < 本文件路径
-- 勿用 PowerShell「Get-Content | mysql」，否则中文可能变为问号
-- =============================================================================

SET NAMES utf8mb4;

-- 分类
INSERT IGNORE INTO arc_book_category (id, name, image, banner, sort, status, pid) VALUES
(1, '经典文献', '/archive/liebiao.png', '', 1, 1, 0),
(2, '数据管理', '/archive/liebiao2.png', '', 2, 1, 0),
(3, '实战课程', '/archive/liebiao.png', '', 3, 1, 0);

-- 图书（id 固定便于小程序联调）
INSERT IGNORE INTO arc_book (id, category_id, title, display_title, intro, display_intro, cover, price, read_count, author, total_pages, max_readable_page, can_read_full, status) VALUES
(1, 1, '阅览阁基础教程', '阅览阁基础教程', '入门教程', '入门教程', '/archive/liebiao.png', 39.00, 120, '张三', 24, 6, 0, 1),
(2, 2, '数据管理实战', '数据管理实战', '实战内容', '实战内容', '/archive/liebiao2.png', 58.00, 86, '李四', 18, 5, 0, 1),
(3, 3, '数据实战', '数据实战', '免费试读', '免费试读', '/archive/liebiao.png', 0.00, 200, '李四', 12, 12, 1, 1),
(4, 1, '企业归档合规指南', '企业归档合规指南', '合规要点与流程说明', '合规要点与流程说明', '/archive/liebiao.png', 45.00, 95, '王五', 20, 8, 0, 1),
(5, 2, '海量档案检索实践', '海量档案检索实践', '检索策略与性能优化', '检索策略与性能优化', '/archive/liebiao2.png', 68.00, 72, '赵六', 16, 4, 0, 1),
(6, 3, '微服务架构手记', '微服务架构手记', '拆分与治理案例', '拆分与治理案例', '/archive/liebiao.png', 29.90, 310, '周七', 10, 4, 0, 1),
(7, 1, '文书档案整理实务', '文书档案整理实务', '组卷、编目与保管期限表应用', '组卷、编目与保管期限表应用', '/archive/liebiao2.png', 36.00, 58, '钱八', 14, 5, 0, 1),
(8, 2, '元数据与著录规范入门', '元数据与著录规范入门', '字段设计、互操作与校验', '字段设计、互操作与校验', '/archive/liebiao.png', 49.50, 33, '孙九', 12, 3, 0, 1),
(9, 3, '开放档案与利用服务', '开放档案与利用服务', '鉴定、脱敏与查阅流程', '鉴定、脱敏与查阅流程', '/archive/liebiao2.png', 0.00, 188, '吴十', 8, 8, 1, 1);

-- 分页（先清再插，避免重复）
DELETE FROM arc_book_page WHERE book_id IN (1, 2, 3, 4, 5, 6, 7, 8, 9);

INSERT INTO arc_book_page (book_id, page_no, image, audio)
SELECT 1, n, '/archive/banner.png', '' FROM (
  SELECT 1 AS n UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL SELECT 10
  UNION ALL SELECT 11 UNION ALL SELECT 12 UNION ALL SELECT 13 UNION ALL SELECT 14 UNION ALL SELECT 15 UNION ALL SELECT 16 UNION ALL SELECT 17 UNION ALL SELECT 18 UNION ALL SELECT 19 UNION ALL SELECT 20
  UNION ALL SELECT 21 UNION ALL SELECT 22 UNION ALL SELECT 23 UNION ALL SELECT 24
) x;

INSERT INTO arc_book_page (book_id, page_no, image, audio)
SELECT 2, n, '/archive/banner.png', '' FROM (
  SELECT 1 AS n UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL SELECT 10
  UNION ALL SELECT 11 UNION ALL SELECT 12 UNION ALL SELECT 13 UNION ALL SELECT 14 UNION ALL SELECT 15 UNION ALL SELECT 16 UNION ALL SELECT 17 UNION ALL SELECT 18
) x;

INSERT INTO arc_book_page (book_id, page_no, image, audio)
SELECT 3, n, '/archive/banner.png', '' FROM (
  SELECT 1 AS n UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL SELECT 10
  UNION ALL SELECT 11 UNION ALL SELECT 12
) x;

INSERT INTO arc_book_page (book_id, page_no, image, audio)
SELECT 4, n, '/archive/banner.png', '' FROM (
  SELECT 1 AS n UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL SELECT 10
  UNION ALL SELECT 11 UNION ALL SELECT 12 UNION ALL SELECT 13 UNION ALL SELECT 14 UNION ALL SELECT 15 UNION ALL SELECT 16 UNION ALL SELECT 17 UNION ALL SELECT 18 UNION ALL SELECT 19 UNION ALL SELECT 20
) x;

INSERT INTO arc_book_page (book_id, page_no, image, audio)
SELECT 5, n, '/archive/banner.png', '' FROM (
  SELECT 1 AS n UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL SELECT 10
  UNION ALL SELECT 11 UNION ALL SELECT 12 UNION ALL SELECT 13 UNION ALL SELECT 14 UNION ALL SELECT 15 UNION ALL SELECT 16
) x;

INSERT INTO arc_book_page (book_id, page_no, image, audio)
SELECT 6, n, '/archive/banner.png', '' FROM (
  SELECT 1 AS n UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL SELECT 10
) x;

INSERT INTO arc_book_page (book_id, page_no, image, audio)
SELECT 7, n, '/archive/banner.png', '' FROM (
  SELECT 1 AS n UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL SELECT 10
  UNION ALL SELECT 11 UNION ALL SELECT 12 UNION ALL SELECT 13 UNION ALL SELECT 14
) x;

INSERT INTO arc_book_page (book_id, page_no, image, audio)
SELECT 8, n, '/archive/banner.png', '' FROM (
  SELECT 1 AS n UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9 UNION ALL SELECT 10
  UNION ALL SELECT 11 UNION ALL SELECT 12
) x;

INSERT INTO arc_book_page (book_id, page_no, image, audio)
SELECT 9, n, '/archive/banner.png', '' FROM (
  SELECT 1 AS n UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8
) x;

-- 轮播
DELETE FROM arc_reading_banner WHERE id BETWEEN 1 AND 4;
INSERT INTO arc_reading_banner (id, image, book_id, sort, status) VALUES
(1, '/archive/banner.png', 1, 1, 1),
(2, '/archive/banner.png', 2, 2, 1),
(3, '/archive/banner.png', 3, 3, 1),
(4, '/archive/banner.png', 1, 4, 1);

-- VIP 套餐：月度 1 个月 / 季度 3 个月 / 年度 1 年（365 天）
INSERT INTO arc_vip_package (id, name, price, days, months, sort, status) VALUES
(1, '月度会员（1个月）', 18.00, 30, 0, 1, 1),
(2, '季度会员（3个月）', 48.00, 0, 3, 2, 1),
(3, '年度会员（1年）', 168.00, 365, 0, 3, 1)
ON DUPLICATE KEY UPDATE
  name = VALUES(name),
  price = VALUES(price),
  days = VALUES(days),
  months = VALUES(months),
  sort = VALUES(sort),
  status = VALUES(status);

-- 企业
INSERT IGNORE INTO arc_enterprise (id, name, description, status) VALUES
(1, '演示企业', '可申请加入', 1);

-- CMS
INSERT INTO arc_cms_page (page_key, title, content_html) VALUES
('about', '关于我们', '<h1>关于阅览阁</h1><p>本页由数据库 arc_cms_page 提供。</p>')
ON DUPLICATE KEY UPDATE title = VALUES(title), content_html = VALUES(content_html);

USE guidangyun;
-- 演示账号：登录名 demo，密码 123456（BCrypt）
INSERT INTO arc_user (openid, nickname, avatar, lang, vip_expire_time, login_account, password_hash, status) VALUES
(NULL, '演示账号', '', 'zh', 0, 'demo', '$2b$12$ynwl0msfJb.EvJY.APddF.EeARaT5rfzt7zmMT.bkrm7P.idX9/Lu', 1)
ON DUPLICATE KEY UPDATE nickname = VALUES(nickname);

-- 注意：若 login_account 唯一冲突，请手工删除旧 demo 用户后重试本段

USE guidangyun;
CREATE TABLE IF NOT EXISTS `arc_enterprise_book` (
                                                     `id`            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
                                                     `enterprise_id` BIGINT UNSIGNED NOT NULL,
                                                     `book_id`       BIGINT UNSIGNED NOT NULL,
                                                     `create_time`   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                                     PRIMARY KEY (`id`),
                                                     UNIQUE KEY `uk_arc_ent_book` (`enterprise_id`, `book_id`),
                                                     KEY `idx_arc_ent_book_book` (`book_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='企业绑定书籍';

USE guidangyun;
ALTER TABLE `arc_book_category`
    ADD COLUMN `pid` BIGINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '父分类ID，0表示顶级' AFTER `status`,
    ADD INDEX `idx_arc_book_category_pid` (`pid`);