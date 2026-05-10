/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80036
 Source Host           : localhost:3306
 Source Schema         : yuelange

 Target Server Type    : MySQL
 Target Server Version : 80036
 File Encoding         : 65001

 Date: 10/05/2026 17:29:07
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for arc_book
-- ----------------------------
DROP TABLE IF EXISTS `arc_book`;
CREATE TABLE `arc_book`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `category_id` bigint(0) UNSIGNED NOT NULL DEFAULT 0,
  `title` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `display_title` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `intro` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '简介',
  `display_intro` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL,
  `cover` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '封面相对或绝对 URL',
  `price` decimal(10, 2) NOT NULL COMMENT '售价；前端可能格式化为字符串展示',
  `read_count` int(0) UNSIGNED NOT NULL DEFAULT 0,
  `author` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `total_pages` int(0) UNSIGNED NOT NULL DEFAULT 0,
  `max_readable_page` int(0) UNSIGNED NOT NULL DEFAULT 0 COMMENT '未购买/非VIP时最多可读页数',
  `can_read_full` tinyint(1) NOT NULL DEFAULT 0 COMMENT '1 全员可读全书',
  `status` tinyint(0) NOT NULL DEFAULT 1 COMMENT '1上架',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_arc_book_category`(`category_id`) USING BTREE,
  CONSTRAINT `fk_arc_book_category` FOREIGN KEY (`category_id`) REFERENCES `arc_book_category` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '书籍' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_book
-- ----------------------------
INSERT INTO `arc_book` VALUES (2, 2, '数据管理实战', '数据管理实战', '实战内容', '实战内容', '/uploads/90d4c617a86c492fb545827144650e49.jpg', 58.00, 86, '李四', 18, 5, 0, 1, '2026-04-10 18:12:21', '2026-05-10 15:14:38');
INSERT INTO `arc_book` VALUES (3, 3, '数据实战', '数据实战', '免费试读', '免费试读', '/uploads/2e5bcc16a7e8471e928d44effdf5ab0c.jpg', 0.00, 200, '李四', 12, 12, 1, 1, '2026-04-10 18:12:21', '2026-05-10 15:14:27');
INSERT INTO `arc_book` VALUES (4, 4, '企业归档合规指南', '企业归档合规指南', '合规要点与流程说明', '合规要点与流程说明', '/uploads/0e37d2b170794924832f2a837b9085a8.jpg', 45.00, 95, '王五', 20, 8, 0, 1, '2026-04-14 10:22:40', '2026-05-10 15:13:02');
INSERT INTO `arc_book` VALUES (5, 2, '海量档案检索实践', '海量档案检索实践', '检索策略与性能优化', '检索策略与性能优化', '/uploads/86ca0de7f59847a189dc72917e35d6f6.jpg', 68.00, 72, '赵六', 16, 4, 0, 1, '2026-04-14 10:22:40', '2026-05-10 15:13:08');
INSERT INTO `arc_book` VALUES (6, 4, '微服务架构手记', '微服务架构手记', '拆分与治理案例', '拆分与治理案例', '/uploads/f282c4a0af984780bfcec0434612c109.jpg', 29.90, 310, '周七', 10, 3, 1, 1, '2026-04-14 10:22:40', '2026-05-10 15:13:21');
INSERT INTO `arc_book` VALUES (7, 4, '文书档案整理实务', '文书档案整理实务', '组卷、编目与保管期限表应用', '组卷、编目与保管期限表应用', '/uploads/d339f68cf028405aba2e588654ad4dec.jpg', 36.00, 58, '钱八', 14, 5, 0, 1, '2026-04-14 10:22:40', '2026-05-10 15:19:07');
INSERT INTO `arc_book` VALUES (8, 2, '元数据与著录规范入门', '元数据与著录规范入门', '字段设计、互操作与校验', '字段设计、互操作与校验', '/uploads/5e150660abe4425f85ac6cffa552e2a3.jpg', 49.50, 33, '孙九', 12, 3, 0, 1, '2026-04-14 10:22:40', '2026-05-10 15:14:53');
INSERT INTO `arc_book` VALUES (9, 4, '开放档案与利用服务', '开放档案与利用服务', '鉴定、脱敏与查阅流程', '鉴定、脱敏与查阅流程', '/uploads/55e9861ba498425d8be715f94a4d366f.jpg', 0.00, 188, '吴十', 8, 8, 1, 1, '2026-04-14 10:22:40', '2026-05-10 15:15:25');
INSERT INTO `arc_book` VALUES (10, 3, '数据库实战课程', '数据库实战课程', '', '', '/uploads/65451054844941a788ef003a7e1f0db6.jpg', 99.00, 0, '郭', 20, 5, 0, 1, '2026-04-14 16:28:38', '2026-05-10 15:15:16');
INSERT INTO `arc_book` VALUES (11, 3, '假如给我三天光明', '假如给我三天光明', '', '', '/uploads/6ac57afba15c499c9eef4ced36b1d465.jpg', 50.00, 100, '海伦凯勒', 10, 2, 0, 1, '2026-04-15 16:21:59', '2026-05-10 15:15:07');
INSERT INTO `arc_book` VALUES (12, 15, '数学建模', '数学建模', '', '', '/uploads/c63c23ed30b54c91a20cbed784b889ea.jpg', 0.00, 0, '', 15, 15, 0, 1, '2026-04-15 16:40:30', '2026-05-10 15:12:55');
INSERT INTO `arc_book` VALUES (13, 14, '计算机网络基础教程', '计算机网络基础教程', '', '', '/uploads/6f3fd21b2514478abf44cb97b2544903.jpg', 89.00, 10000, '匿名', 20, 3, 0, 1, '2026-04-15 16:48:43', '2026-05-10 15:09:07');

-- ----------------------------
-- Table structure for arc_book_category
-- ----------------------------
DROP TABLE IF EXISTS `arc_book_category`;
CREATE TABLE `arc_book_category`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `image` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '分类图',
  `banner` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '预留',
  `sort` int(0) NOT NULL DEFAULT 0,
  `status` tinyint(0) NOT NULL DEFAULT 1,
  `pid` bigint(0) UNSIGNED NOT NULL DEFAULT 0 COMMENT '父分类ID，0表示顶级',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_arc_book_category_pid`(`pid`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '书籍分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_book_category
-- ----------------------------
INSERT INTO `arc_book_category` VALUES (1, '经典文献', '', '', 1, 1, 1, '2026-04-10 18:12:21', '2026-04-17 10:36:55');
INSERT INTO `arc_book_category` VALUES (2, '数据管理', '/static/archive/liebiao2.png', '', 2, 1, 0, '2026-04-10 18:12:21', '2026-04-14 10:04:53');
INSERT INTO `arc_book_category` VALUES (3, '实战课程', '/static/archive/liebiao.png', '', 3, 1, 0, '2026-04-10 18:12:21', '2026-04-14 10:04:53');
INSERT INTO `arc_book_category` VALUES (4, '热门书籍', '/static/archive/liebiao.png', '', 4, 1, 0, '2026-04-14 10:34:09', '2026-04-14 10:34:11');
INSERT INTO `arc_book_category` VALUES (7, '国内名著', '', '', 5, 1, 1, '2026-04-17 10:37:47', '2026-04-17 10:38:01');
INSERT INTO `arc_book_category` VALUES (8, '热门分类1', '', '', 1, 1, 2, '2026-04-17 14:09:10', '2026-04-17 14:09:10');
INSERT INTO `arc_book_category` VALUES (9, '热门分类2', '', '', 2, 1, 2, '2026-04-17 14:17:24', '2026-04-17 14:17:24');
INSERT INTO `arc_book_category` VALUES (10, '热门分类3', '', '', 3, 1, 2, '2026-04-17 14:17:38', '2026-04-17 14:17:38');
INSERT INTO `arc_book_category` VALUES (11, '名著书籍', '', '', 5, 1, 0, '2026-04-17 14:37:53', '2026-04-17 14:37:53');
INSERT INTO `arc_book_category` VALUES (12, '分类2', '', '', 0, 1, 8, '2026-04-17 16:46:54', '2026-04-17 16:46:54');
INSERT INTO `arc_book_category` VALUES (13, '分类12', '', '', 0, 1, 12, '2026-04-18 22:21:29', '2026-04-18 22:21:29');
INSERT INTO `arc_book_category` VALUES (14, '111', '', '', 0, 1, 13, '2026-04-20 09:14:37', '2026-04-20 09:14:37');
INSERT INTO `arc_book_category` VALUES (15, '分类3', '', '', 0, 1, 8, '2026-04-20 10:30:24', '2026-04-20 10:30:37');

-- ----------------------------
-- Table structure for arc_book_page
-- ----------------------------
DROP TABLE IF EXISTS `arc_book_page`;
CREATE TABLE `arc_book_page`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `book_id` bigint(0) UNSIGNED NOT NULL,
  `page_no` int(0) UNSIGNED NOT NULL COMMENT '从 1 开始',
  `image` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `audio` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_arc_book_page`(`book_id`, `page_no`) USING BTREE,
  CONSTRAINT `fk_arc_book_page_book` FOREIGN KEY (`book_id`) REFERENCES `arc_book` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 388 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '书籍分页资源' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_book_page
-- ----------------------------
INSERT INTO `arc_book_page` VALUES (106, 2, 1, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (107, 2, 2, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (108, 2, 3, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (109, 2, 4, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (110, 2, 5, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (111, 2, 6, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (112, 2, 7, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (113, 2, 8, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (114, 2, 9, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (115, 2, 10, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (116, 2, 11, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (117, 2, 12, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (118, 2, 13, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (119, 2, 14, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (120, 2, 15, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (121, 2, 16, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (122, 2, 17, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (123, 2, 18, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (137, 3, 1, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (138, 3, 2, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (139, 3, 3, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (140, 3, 4, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (141, 3, 5, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (142, 3, 6, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (143, 3, 7, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (144, 3, 8, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (145, 3, 9, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (146, 3, 10, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (147, 3, 11, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (148, 3, 12, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (274, 4, 1, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (275, 4, 2, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (276, 4, 3, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (277, 4, 4, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (278, 4, 5, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (279, 4, 6, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (280, 4, 7, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (281, 4, 8, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (282, 4, 9, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (283, 4, 10, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (284, 4, 11, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (285, 4, 12, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (286, 4, 13, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (287, 4, 14, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (288, 4, 15, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (289, 4, 16, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (290, 4, 17, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (291, 4, 18, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (292, 4, 19, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (293, 4, 20, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (305, 5, 1, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (306, 5, 2, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (307, 5, 3, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (308, 5, 4, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (309, 5, 5, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (310, 5, 6, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (311, 5, 7, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (312, 5, 8, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (313, 5, 9, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (314, 5, 10, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (315, 5, 11, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (316, 5, 12, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (317, 5, 13, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (318, 5, 14, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (319, 5, 15, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (320, 5, 16, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (336, 6, 1, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (337, 6, 2, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (338, 6, 3, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (339, 6, 4, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (340, 6, 5, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (341, 6, 6, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (342, 6, 7, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (343, 6, 8, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (344, 6, 9, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (345, 6, 10, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (351, 7, 1, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (352, 7, 2, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (353, 7, 3, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (354, 7, 4, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (355, 7, 5, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (356, 7, 6, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (357, 7, 7, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (358, 7, 8, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (359, 7, 9, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (360, 7, 10, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (361, 7, 11, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (362, 7, 12, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (363, 7, 13, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (364, 7, 14, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (366, 8, 1, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (367, 8, 2, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (368, 8, 3, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (369, 8, 4, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (370, 8, 5, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (371, 8, 6, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (372, 8, 7, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (373, 8, 8, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (374, 8, 9, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (375, 8, 10, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (376, 8, 11, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (377, 8, 12, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (381, 9, 1, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (382, 9, 2, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (383, 9, 3, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (384, 9, 4, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (385, 9, 5, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (386, 9, 6, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (387, 9, 7, '/archive/banner.png', '');
INSERT INTO `arc_book_page` VALUES (388, 9, 8, '/archive/banner.png', '');

-- ----------------------------
-- Table structure for arc_enterprise
-- ----------------------------
DROP TABLE IF EXISTS `arc_enterprise`;
CREATE TABLE `arc_enterprise`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `name` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `description` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '对应代码里 desc',
  `status` tinyint(0) NOT NULL DEFAULT 1,
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '企业' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_enterprise
-- ----------------------------
INSERT INTO `arc_enterprise` VALUES (1, '演示企业', '可申请加入', 1, '2026-04-10 18:12:21');
INSERT INTO `arc_enterprise` VALUES (3, '十一科技', '', 1, '2026-04-17 15:05:15');

-- ----------------------------
-- Table structure for arc_enterprise_apply
-- ----------------------------
DROP TABLE IF EXISTS `arc_enterprise_apply`;
CREATE TABLE `arc_enterprise_apply`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) UNSIGNED NOT NULL,
  `enterprise_id` bigint(0) UNSIGNED NOT NULL,
  `realname` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `mobile` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `position` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `status` tinyint(0) NOT NULL DEFAULT 0 COMMENT '0待审 1通过 2拒绝（扩展）',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_arc_ent_apply_user`(`user_id`) USING BTREE,
  INDEX `idx_arc_ent_apply_ent`(`enterprise_id`) USING BTREE,
  CONSTRAINT `fk_arc_ent_apply_ent` FOREIGN KEY (`enterprise_id`) REFERENCES `arc_enterprise` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_arc_ent_apply_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '企业员工申请' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_enterprise_apply
-- ----------------------------
INSERT INTO `arc_enterprise_apply` VALUES (1, 2, 1, '陈嘉乐', '12345678900', '运营部 · 前端', 0, '2026-04-14 17:39:28', '2026-04-17 15:04:56');

-- ----------------------------
-- Table structure for arc_enterprise_book
-- ----------------------------
DROP TABLE IF EXISTS `arc_enterprise_book`;
CREATE TABLE `arc_enterprise_book`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `enterprise_id` bigint(0) UNSIGNED NOT NULL,
  `book_id` bigint(0) UNSIGNED NOT NULL,
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_arc_ent_book`(`enterprise_id`, `book_id`) USING BTREE,
  INDEX `idx_arc_ent_book_book`(`book_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '企业绑定书籍' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_enterprise_book
-- ----------------------------
INSERT INTO `arc_enterprise_book` VALUES (1, 1, 12, '2026-04-17 10:08:17');
INSERT INTO `arc_enterprise_book` VALUES (2, 1, 11, '2026-04-17 10:08:17');
INSERT INTO `arc_enterprise_book` VALUES (3, 1, 10, '2026-04-17 10:08:17');
INSERT INTO `arc_enterprise_book` VALUES (4, 1, 13, '2026-04-17 10:08:17');
INSERT INTO `arc_enterprise_book` VALUES (5, 2, 13, '2026-04-17 10:08:29');
INSERT INTO `arc_enterprise_book` VALUES (6, 2, 12, '2026-04-17 10:08:29');
INSERT INTO `arc_enterprise_book` VALUES (7, 2, 11, '2026-04-17 10:08:29');
INSERT INTO `arc_enterprise_book` VALUES (8, 2, 10, '2026-04-17 10:08:29');
INSERT INTO `arc_enterprise_book` VALUES (9, 2, 9, '2026-04-17 10:08:29');

-- ----------------------------
-- Table structure for arc_feedback
-- ----------------------------
DROP TABLE IF EXISTS `arc_feedback`;
CREATE TABLE `arc_feedback`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) UNSIGNED NULL DEFAULT NULL COMMENT '可匿名时为空',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `images` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '多图 URL 逗号分隔或 JSON',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_arc_feedback_user`(`user_id`) USING BTREE,
  CONSTRAINT `fk_arc_feedback_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '意见反馈' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_feedback
-- ----------------------------
INSERT INTO `arc_feedback` VALUES (1, 2, 'qwbqasbasj', '', '2026-04-14 14:40:52');
INSERT INTO `arc_feedback` VALUES (5, 2, 'pl,okm', 'http://localhost:8080/uploads/f1f9ab2a24784b5da8bc5753143dd2c2.png', '2026-04-17 11:12:03');
INSERT INTO `arc_feedback` VALUES (6, 2, 'plmoknijnbubhhb', 'http://localhost:8080/uploads/3ce8bc2ba34142c282dc01972e52458e.jpg,http://localhost:8080/uploads/ace2d56fd053437b9c5071d79763e072.png', '2026-04-17 11:12:44');

-- ----------------------------
-- Table structure for arc_order_book
-- ----------------------------
DROP TABLE IF EXISTS `arc_order_book`;
CREATE TABLE `arc_order_book`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `user_id` bigint(0) UNSIGNED NOT NULL,
  `book_id` bigint(0) UNSIGNED NOT NULL,
  `amount` decimal(10, 2) NOT NULL,
  `pay_status` tinyint(0) NOT NULL DEFAULT 0 COMMENT '0待支付 1已支付',
  `pay_time` datetime(0) NULL DEFAULT NULL,
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_arc_order_book_no`(`order_no`) USING BTREE,
  INDEX `idx_arc_order_book_user_book`(`user_id`, `book_id`) USING BTREE,
  INDEX `fk_arc_order_book_book`(`book_id`) USING BTREE,
  CONSTRAINT `fk_arc_order_book_book` FOREIGN KEY (`book_id`) REFERENCES `arc_book` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_arc_order_book_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '单本购书订单' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_order_book
-- ----------------------------
INSERT INTO `arc_order_book` VALUES (1, 'BOOK1776132512129', 2, 2, 58.00, 1, '2026-04-14 10:08:32', '2026-04-14 10:08:32');
INSERT INTO `arc_order_book` VALUES (2, 'BOOK1776135361369', 2, 7, 36.00, 1, '2026-04-14 10:56:01', '2026-04-14 10:56:01');
INSERT INTO `arc_order_book` VALUES (3, 'BOOK1776135838663', 2, 6, 29.90, 1, '2026-04-14 11:03:58', '2026-04-14 11:03:58');
INSERT INTO `arc_order_book` VALUES (4, 'BOOK1776136251233', 2, 8, 49.50, 1, '2026-04-14 11:10:51', '2026-04-14 11:10:51');
INSERT INTO `arc_order_book` VALUES (5, 'BOOK1776154563990', 2, 5, 68.00, 1, '2026-04-14 16:16:03', '2026-04-14 16:16:03');

-- ----------------------------
-- Table structure for arc_order_vip
-- ----------------------------
DROP TABLE IF EXISTS `arc_order_vip`;
CREATE TABLE `arc_order_vip`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '业务单号',
  `user_id` bigint(0) UNSIGNED NOT NULL,
  `package_id` int(0) UNSIGNED NOT NULL,
  `days_granted` int(0) UNSIGNED NOT NULL DEFAULT 0 COMMENT '实际延长会员天数',
  `amount` decimal(10, 2) NOT NULL,
  `pay_status` tinyint(0) NOT NULL DEFAULT 0 COMMENT '0待支付 1已支付 2关闭',
  `pay_time` datetime(0) NULL DEFAULT NULL,
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_arc_order_vip_no`(`order_no`) USING BTREE,
  INDEX `idx_arc_order_vip_user`(`user_id`) USING BTREE,
  CONSTRAINT `fk_arc_order_vip_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'VIP订单' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_order_vip
-- ----------------------------
INSERT INTO `arc_order_vip` VALUES (1, 'VIP1775871481083', 2, 1, 30, 18.00, 1, '2026-04-11 09:38:01', '2026-04-11 09:38:01');
INSERT INTO `arc_order_vip` VALUES (2, 'VIP1776148811321', 2, 1, 30, 18.00, 1, '2026-04-14 14:40:11', '2026-04-14 14:40:11');
INSERT INTO `arc_order_vip` VALUES (3, 'VIP1776157484560', 2, 3, 365, 168.00, 1, '2026-04-14 17:04:44', '2026-04-14 17:04:44');
INSERT INTO `arc_order_vip` VALUES (4, 'VIP1778393322101', 2, 3, 365, 168.00, 1, '2026-05-10 14:08:42', '2026-05-10 14:08:42');

-- ----------------------------
-- Table structure for arc_reading_banner
-- ----------------------------
DROP TABLE IF EXISTS `arc_reading_banner`;
CREATE TABLE `arc_reading_banner`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `image` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `book_id` bigint(0) UNSIGNED NOT NULL DEFAULT 0,
  `sort` int(0) NOT NULL DEFAULT 0,
  `status` tinyint(0) NOT NULL DEFAULT 1,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_arc_banner_book`(`book_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '阅读首页轮播' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_reading_banner
-- ----------------------------
INSERT INTO `arc_reading_banner` VALUES (1, '/uploads/3660435c311046059523e1518345c325.jpg', 3, 1, 1);
INSERT INTO `arc_reading_banner` VALUES (2, '/uploads/f6c2d2495dbf40938e63ee6b109a10d7.jpg', 2, 2, 1);
INSERT INTO `arc_reading_banner` VALUES (3, '/uploads/f60506455c484b5993f2afe787d0b781.jpg', 4, 3, 1);
INSERT INTO `arc_reading_banner` VALUES (4, '/uploads/abcbc59f60034a5493c32b7e341598e4.jpg', 5, 4, 1);
INSERT INTO `arc_reading_banner` VALUES (5, '/uploads/f2d450b3be4d4f1183d23603f6727068.jpg', 6, 5, 1);
INSERT INTO `arc_reading_banner` VALUES (6, '/uploads/fce735b94bbf422b9c5e6228a87aec3d.jpg', 12, 6, 1);

-- ----------------------------
-- Table structure for arc_upload_file
-- ----------------------------
DROP TABLE IF EXISTS `arc_upload_file`;
CREATE TABLE `arc_upload_file`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) UNSIGNED NULL DEFAULT NULL,
  `original_name` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `stored_path` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '相对站点或磁盘路径',
  `mime_type` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `size_bytes` bigint(0) UNSIGNED NOT NULL DEFAULT 0,
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_arc_upload_user`(`user_id`) USING BTREE,
  CONSTRAINT `fk_arc_upload_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '上传文件记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_upload_file
-- ----------------------------

-- ----------------------------
-- Table structure for arc_user
-- ----------------------------
DROP TABLE IF EXISTS `arc_user`;
CREATE TABLE `arc_user`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键用户ID',
  `openid` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '微信小程序 openid，NULL 表示非微信渠道',
  `unionid` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '微信 unionid',
  `nickname` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '昵称',
  `avatar` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '头像 URL',
  `lang` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'zh' COMMENT '偏好语言',
  `vip_expire_time` bigint(0) UNSIGNED NOT NULL DEFAULT 0 COMMENT 'VIP 到期 Unix 秒，与 ArchiveUser.vipExpireTime 一致',
  `login_account` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '账号密码登录账号（passport）',
  `password_hash` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT 'BCrypt 密码摘要，微信用户为空串',
  `status` tinyint(0) NOT NULL DEFAULT 1 COMMENT '1正常 0禁用',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_arc_user_openid`(`openid`) USING BTREE,
  UNIQUE INDEX `uk_arc_user_login_account`(`login_account`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_user
-- ----------------------------
INSERT INTO `arc_user` VALUES (1, 'ozTiH1-ToWIdYC9WnhqB-caB8tqc', NULL, '微信读者', '', 'zh', 0, NULL, '', 1, '2026-04-10 18:14:28', '2026-04-10 18:14:28');
INSERT INTO `arc_user` VALUES (2, 'mock_openid_wx98c5471c23c7c363', NULL, '微信读者', 'http://localhost:8080/uploads/c0ed421de47c40baaf6c58d06efba96f.png', 'zh', 1844127481, NULL, '', 1, '2026-04-10 23:45:06', '2026-05-10 15:06:44');
INSERT INTO `arc_user` VALUES (4, NULL, NULL, '演示账号', '', 'zh', 0, 'demo', '$2b$12$ynwl0msfJb.EvJY.APddF.EeARaT5rfzt7zmMT.bkrm7P.idX9/Lu', 1, '2026-04-14 14:59:46', '2026-04-14 14:59:46');

-- ----------------------------
-- Table structure for arc_user_bookshelf
-- ----------------------------
DROP TABLE IF EXISTS `arc_user_bookshelf`;
CREATE TABLE `arc_user_bookshelf`  (
  `user_id` bigint(0) UNSIGNED NOT NULL,
  `book_id` bigint(0) UNSIGNED NOT NULL,
  `last_page` int(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '最近阅读页码',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`user_id`, `book_id`) USING BTREE,
  INDEX `fk_arc_shelf_book`(`book_id`) USING BTREE,
  CONSTRAINT `fk_arc_shelf_book` FOREIGN KEY (`book_id`) REFERENCES `arc_book` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_arc_shelf_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户书架与进度' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_user_bookshelf
-- ----------------------------
INSERT INTO `arc_user_bookshelf` VALUES (2, 9, 1, '2026-04-16 14:28:39');
INSERT INTO `arc_user_bookshelf` VALUES (2, 12, 5, '2026-05-10 15:07:38');

-- ----------------------------
-- Table structure for arc_user_favorite
-- ----------------------------
DROP TABLE IF EXISTS `arc_user_favorite`;
CREATE TABLE `arc_user_favorite`  (
  `user_id` bigint(0) UNSIGNED NOT NULL,
  `book_id` bigint(0) UNSIGNED NOT NULL,
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`user_id`, `book_id`) USING BTREE,
  INDEX `fk_arc_fav_book`(`book_id`) USING BTREE,
  CONSTRAINT `fk_arc_fav_book` FOREIGN KEY (`book_id`) REFERENCES `arc_book` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_arc_fav_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户收藏' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_user_favorite
-- ----------------------------
INSERT INTO `arc_user_favorite` VALUES (2, 3, '2026-04-11 09:22:45');

-- ----------------------------
-- Table structure for arc_user_search_history
-- ----------------------------
DROP TABLE IF EXISTS `arc_user_search_history`;
CREATE TABLE `arc_user_search_history`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) UNSIGNED NOT NULL,
  `keyword` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_arc_search_user_time`(`user_id`, `create_time`) USING BTREE,
  CONSTRAINT `fk_arc_search_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户搜索历史' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_user_search_history
-- ----------------------------
INSERT INTO `arc_user_search_history` VALUES (7, 2, '郭', '2026-04-14 17:36:14');
INSERT INTO `arc_user_search_history` VALUES (8, 2, '李', '2026-04-16 14:12:30');
INSERT INTO `arc_user_search_history` VALUES (9, 2, '1', '2026-04-16 14:19:53');
INSERT INTO `arc_user_search_history` VALUES (10, 2, '1', '2026-04-16 14:23:22');
INSERT INTO `arc_user_search_history` VALUES (11, 2, '1', '2026-04-16 14:23:53');
INSERT INTO `arc_user_search_history` VALUES (12, 2, '1', '2026-04-16 17:09:58');
INSERT INTO `arc_user_search_history` VALUES (13, 2, '李', '2026-04-16 17:10:01');

-- ----------------------------
-- Table structure for arc_user_token
-- ----------------------------
DROP TABLE IF EXISTS `arc_user_token`;
CREATE TABLE `arc_user_token`  (
  `token` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT 'UUID 去横线 32 位或自定义',
  `user_id` bigint(0) UNSIGNED NOT NULL,
  `expire_time` bigint(0) UNSIGNED NOT NULL DEFAULT 0 COMMENT '0 表示不过期（与当前内存版一致时可填0）',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`token`) USING BTREE,
  INDEX `idx_arc_user_token_uid`(`user_id`) USING BTREE,
  CONSTRAINT `fk_arc_user_token_user` FOREIGN KEY (`user_id`) REFERENCES `arc_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户会话Token' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_user_token
-- ----------------------------
INSERT INTO `arc_user_token` VALUES ('0088efd5ec5245dea28d614bb1372b11', 2, 0, '2026-04-10 23:48:25');
INSERT INTO `arc_user_token` VALUES ('0213a5171008458ca9d3acfdfed9b229', 2, 0, '2026-05-10 14:07:44');
INSERT INTO `arc_user_token` VALUES ('03441cfb482d41558de26c2c3870dd66', 2, 0, '2026-04-15 11:50:47');
INSERT INTO `arc_user_token` VALUES ('039685e88b6f4ec2968b3d8b5c1d5151', 2, 0, '2026-04-14 10:55:36');
INSERT INTO `arc_user_token` VALUES ('05050d0920474f3fb9db5432ea4575f9', 2, 0, '2026-04-14 11:10:27');
INSERT INTO `arc_user_token` VALUES ('05221f05ba1e445781b74a9391851272', 2, 0, '2026-04-11 11:57:25');
INSERT INTO `arc_user_token` VALUES ('067f1c2587a8480bb821baadde7fc6bb', 2, 0, '2026-04-15 11:37:00');
INSERT INTO `arc_user_token` VALUES ('087affd635544e749fed3667bbc0b49c', 2, 0, '2026-04-15 15:45:53');
INSERT INTO `arc_user_token` VALUES ('08fa65be4a3945c9a97f972d02489db9', 2, 0, '2026-04-16 16:40:14');
INSERT INTO `arc_user_token` VALUES ('09aeceeff0d04c7382a227251607675f', 2, 0, '2026-04-18 22:40:34');
INSERT INTO `arc_user_token` VALUES ('09ef370370004af28c0a9ad79ed99023', 2, 0, '2026-04-20 10:14:47');
INSERT INTO `arc_user_token` VALUES ('0c45d9b49f5e4c318af3dd528c207607', 2, 0, '2026-04-15 16:28:28');
INSERT INTO `arc_user_token` VALUES ('0f553e92b0b3462e87ccb30899e3dc5b', 2, 0, '2026-04-15 14:39:18');
INSERT INTO `arc_user_token` VALUES ('0fb819c662be4b53948d300ddb97fdc6', 2, 0, '2026-04-16 11:16:45');
INSERT INTO `arc_user_token` VALUES ('110a033ad8db432d9d40f7fbecbe0e2e', 2, 0, '2026-04-14 10:50:53');
INSERT INTO `arc_user_token` VALUES ('134bd8d7ab0042e9a8728d2594aa036c', 4, 0, '2026-04-14 16:58:26');
INSERT INTO `arc_user_token` VALUES ('171bde9995a54b858d4d13a729678b11', 2, 0, '2026-04-15 11:34:09');
INSERT INTO `arc_user_token` VALUES ('17c4518f7351400ea8d5bca105f3b621', 2, 0, '2026-04-14 10:44:19');
INSERT INTO `arc_user_token` VALUES ('17fe13d2fedc43b6adb3aaa48cce465b', 2, 0, '2026-04-11 16:06:30');
INSERT INTO `arc_user_token` VALUES ('1864f9997ab640c9b596ef0fd6df23ed', 2, 0, '2026-04-15 11:56:08');
INSERT INTO `arc_user_token` VALUES ('1bf3fff7f99b4d5fb7983278812ee918', 2, 0, '2026-05-10 15:19:53');
INSERT INTO `arc_user_token` VALUES ('1d04962c3d624fb9975789d9a5d701cc', 2, 0, '2026-04-18 22:23:50');
INSERT INTO `arc_user_token` VALUES ('1d141c864e954a7f96418ebab23f07bc', 2, 0, '2026-04-18 22:14:09');
INSERT INTO `arc_user_token` VALUES ('1dc29cf9992845bbb542b6cb79034021', 2, 0, '2026-04-15 10:41:58');
INSERT INTO `arc_user_token` VALUES ('1e6d4fc53b4e4a678ec8fb3e43894fd1', 2, 0, '2026-04-17 16:57:01');
INSERT INTO `arc_user_token` VALUES ('1eac67ae718b4f2f8c6ef41e982f3280', 2, 0, '2026-04-11 11:55:03');
INSERT INTO `arc_user_token` VALUES ('1eada1cc7838420aa516722642546f04', 2, 0, '2026-04-15 14:20:33');
INSERT INTO `arc_user_token` VALUES ('1f14a493c2754cf6ae2c120e71662003', 2, 0, '2026-04-14 09:47:35');
INSERT INTO `arc_user_token` VALUES ('209d7ad6f35747e9b295f10c06295203', 2, 0, '2026-04-15 10:34:34');
INSERT INTO `arc_user_token` VALUES ('2100182a39f64f2596917501db361e18', 2, 0, '2026-04-15 11:49:00');
INSERT INTO `arc_user_token` VALUES ('2156db30ea834e5db253287f702bf6ad', 2, 0, '2026-04-15 15:07:48');
INSERT INTO `arc_user_token` VALUES ('21f214c98ec74990bbd9a37022df1357', 2, 0, '2026-04-14 09:18:06');
INSERT INTO `arc_user_token` VALUES ('2208a5219cc94167946ac8c03974fdcc', 2, 0, '2026-04-11 16:05:00');
INSERT INTO `arc_user_token` VALUES ('223ab9225cd64a229159434c2c9c3e64', 2, 0, '2026-04-11 15:53:24');
INSERT INTO `arc_user_token` VALUES ('22b26c1cfc794889a832f179d66ed0f7', 2, 0, '2026-04-14 16:28:55');
INSERT INTO `arc_user_token` VALUES ('24924f1008be4574a476a2d4e6b40ed7', 2, 0, '2026-04-17 15:29:08');
INSERT INTO `arc_user_token` VALUES ('24df69fabef44fd59762bb80872edbab', 2, 0, '2026-04-20 10:09:34');
INSERT INTO `arc_user_token` VALUES ('2581cd49fa484917a5eca454f342a889', 2, 0, '2026-04-13 09:15:25');
INSERT INTO `arc_user_token` VALUES ('25e25b7ea2794fb5b880d82b1e00b81c', 2, 0, '2026-04-18 21:31:35');
INSERT INTO `arc_user_token` VALUES ('27f5737d66344a8bbefc3243aeac1063', 2, 0, '2026-04-15 15:57:06');
INSERT INTO `arc_user_token` VALUES ('28828896d7da4f819de6564555199e31', 2, 0, '2026-04-17 14:32:12');
INSERT INTO `arc_user_token` VALUES ('298518c39c6c435ea430f4d4f07791d4', 2, 0, '2026-04-18 22:30:38');
INSERT INTO `arc_user_token` VALUES ('2a3f810e32cc486187c7dd0a35c502cf', 2, 0, '2026-04-17 14:38:11');
INSERT INTO `arc_user_token` VALUES ('2aef49b47f564f8b8bd1618741a1f305', 2, 0, '2026-04-17 16:47:22');
INSERT INTO `arc_user_token` VALUES ('2b0e22b89a5146b6a3eafcfc41015ae9', 2, 0, '2026-04-14 14:38:49');
INSERT INTO `arc_user_token` VALUES ('2bdc86f51de44cde9a612546ff9bd915', 2, 0, '2026-04-14 17:08:37');
INSERT INTO `arc_user_token` VALUES ('2d9162a301b64443bb20eaf76b1939be', 2, 0, '2026-04-15 16:00:30');
INSERT INTO `arc_user_token` VALUES ('2eaac37ce3064999b6cc8683aebc539c', 2, 0, '2026-04-16 16:50:09');
INSERT INTO `arc_user_token` VALUES ('2ee419baf02044fd8055051272b0d4e5', 2, 0, '2026-04-18 21:18:18');
INSERT INTO `arc_user_token` VALUES ('2fc13c13cac94b6dac8a6258d7dbec33', 2, 0, '2026-05-10 14:47:07');
INSERT INTO `arc_user_token` VALUES ('31e039e2452d44f0aa4a9d35a0ed59ac', 2, 0, '2026-04-15 11:27:15');
INSERT INTO `arc_user_token` VALUES ('31e03c535cf946598015880be79170f7', 1, 0, '2026-04-10 23:05:50');
INSERT INTO `arc_user_token` VALUES ('31fe4952751242fead4e9086acc1587b', 2, 0, '2026-04-11 10:09:03');
INSERT INTO `arc_user_token` VALUES ('321bc60a53fd4b28a1bcd888af4313ea', 2, 0, '2026-04-18 21:52:46');
INSERT INTO `arc_user_token` VALUES ('325cdeec0dea42ca924a3a1922635ba7', 2, 0, '2026-04-15 16:40:54');
INSERT INTO `arc_user_token` VALUES ('3274e491b6394be083d77e3a49bfa672', 2, 0, '2026-04-15 09:45:24');
INSERT INTO `arc_user_token` VALUES ('353c7d3dca2e4f57a18a9583131bac79', 2, 0, '2026-04-16 10:07:17');
INSERT INTO `arc_user_token` VALUES ('373745b0df8f4c2fa518d8a48091c419', 2, 0, '2026-04-15 11:48:20');
INSERT INTO `arc_user_token` VALUES ('374c7c1964a64ae286b60d059f52478d', 2, 0, '2026-04-15 10:53:43');
INSERT INTO `arc_user_token` VALUES ('37af4a6a3a6946eab7ecdb4aed13ba07', 2, 0, '2026-04-16 10:16:46');
INSERT INTO `arc_user_token` VALUES ('389cf21a247948b187caf32da5a2d500', 2, 0, '2026-04-14 17:26:00');
INSERT INTO `arc_user_token` VALUES ('38c450757d8c41dbb088c6417bcbd324', 2, 0, '2026-04-15 11:52:31');
INSERT INTO `arc_user_token` VALUES ('3916571657684b66952f2a9fad5e141f', 2, 0, '2026-04-14 17:04:36');
INSERT INTO `arc_user_token` VALUES ('3918fa9d9a4d4334824e38757e645fac', 2, 0, '2026-04-15 16:46:13');
INSERT INTO `arc_user_token` VALUES ('3a0d628e7453469484f2edf7e38dea9b', 2, 0, '2026-04-15 17:50:31');
INSERT INTO `arc_user_token` VALUES ('3bd3a1abddac4fcf964bb1a9b2ed98ca', 2, 0, '2026-04-15 11:40:56');
INSERT INTO `arc_user_token` VALUES ('3cf06b26506d41f9ad8030a29bdbfe2a', 2, 0, '2026-04-15 11:26:55');
INSERT INTO `arc_user_token` VALUES ('3cf1ae3b2256459ab38da99ede5543d7', 2, 0, '2026-04-14 09:30:13');
INSERT INTO `arc_user_token` VALUES ('3cf984ac72364b2194791a79a1a3b44b', 2, 0, '2026-04-15 16:24:15');
INSERT INTO `arc_user_token` VALUES ('3ffd753e33224e2fb4d2223a04e6d937', 2, 0, '2026-04-14 17:45:51');
INSERT INTO `arc_user_token` VALUES ('4044b2685bed4f3db144d08104bb724e', 2, 0, '2026-04-16 14:23:08');
INSERT INTO `arc_user_token` VALUES ('41bdeaf4c136407198d21bdccd7ca2b1', 2, 0, '2026-04-18 21:50:40');
INSERT INTO `arc_user_token` VALUES ('424ca831768f46999af2e1da297bd3ab', 2, 0, '2026-04-18 22:34:14');
INSERT INTO `arc_user_token` VALUES ('431792c3c4894d9eb73e23be109be6ed', 2, 0, '2026-04-11 14:29:47');
INSERT INTO `arc_user_token` VALUES ('43e18df5d6ec4967951fdd740d46f343', 2, 0, '2026-04-11 09:37:39');
INSERT INTO `arc_user_token` VALUES ('45834a85bd59446b93a1e3b304b64c0e', 2, 0, '2026-04-15 16:04:59');
INSERT INTO `arc_user_token` VALUES ('4585b2502b4d4d8eaed14072b5b87a1e', 2, 0, '2026-04-11 11:44:33');
INSERT INTO `arc_user_token` VALUES ('46936c279e8b4596b683b3d64b0867ce', 2, 0, '2026-04-15 14:04:47');
INSERT INTO `arc_user_token` VALUES ('477a3fd6c80843fd90dca90f2ec26d4b', 2, 0, '2026-04-16 11:20:03');
INSERT INTO `arc_user_token` VALUES ('47a5dd7b51804e09ad8d5c0533d03b37', 2, 0, '2026-04-15 17:22:45');
INSERT INTO `arc_user_token` VALUES ('47bcd16d44d44090a25e2ee44b7b947e', 2, 0, '2026-04-14 11:02:31');
INSERT INTO `arc_user_token` VALUES ('47c6783f377c4bbc9a8639b69bfc1012', 2, 0, '2026-04-14 10:47:32');
INSERT INTO `arc_user_token` VALUES ('482fe8417a5749a8b19468fd5268e2e7', 2, 0, '2026-04-16 10:11:40');
INSERT INTO `arc_user_token` VALUES ('493933f2995c4bed86eb256f4be708a3', 2, 0, '2026-04-16 11:24:41');
INSERT INTO `arc_user_token` VALUES ('498a48d7697a446c8166d8e02b97606c', 2, 0, '2026-04-14 17:33:59');
INSERT INTO `arc_user_token` VALUES ('4a85d18799f54b2ca795f46577bc0a99', 2, 0, '2026-04-17 14:19:48');
INSERT INTO `arc_user_token` VALUES ('4abadf58861347e1bdee0e8fce9aea7c', 2, 0, '2026-04-15 09:17:26');
INSERT INTO `arc_user_token` VALUES ('4b2c844279114077b2d72b1640a7575e', 2, 0, '2026-04-17 14:04:05');
INSERT INTO `arc_user_token` VALUES ('4b8aa378acfb464c85d6da2b3b592429', 2, 0, '2026-04-15 10:43:47');
INSERT INTO `arc_user_token` VALUES ('4bc87e786516443abc23e09761220235', 2, 0, '2026-04-15 10:46:47');
INSERT INTO `arc_user_token` VALUES ('4c574631f2f34f00a2cefee14d43fd3c', 2, 0, '2026-04-11 11:48:29');
INSERT INTO `arc_user_token` VALUES ('4d32f7c4cbf5487589a4b051a1446840', 2, 0, '2026-04-15 11:38:24');
INSERT INTO `arc_user_token` VALUES ('4d9aedf9751c47d18eb419ebc39b04ef', 2, 0, '2026-04-10 23:58:10');
INSERT INTO `arc_user_token` VALUES ('4dc5602822d44f48b0d7db3979477616', 2, 0, '2026-04-10 23:58:55');
INSERT INTO `arc_user_token` VALUES ('4f532c4ee5ba4d24a522fb9b5739be7f', 2, 0, '2026-04-16 16:57:18');
INSERT INTO `arc_user_token` VALUES ('4f5a2cd4149743efabd46617015e2381', 2, 0, '2026-04-15 14:06:27');
INSERT INTO `arc_user_token` VALUES ('4f5e4c46761c4d8ab37d9e19331c8af3', 2, 0, '2026-04-17 17:36:14');
INSERT INTO `arc_user_token` VALUES ('4f6ff29fd1ba438aaaf8939a0baa19ab', 2, 0, '2026-04-10 23:45:33');
INSERT INTO `arc_user_token` VALUES ('50a97bf5526f45b98ab5330d829e3d40', 2, 0, '2026-04-15 11:26:09');
INSERT INTO `arc_user_token` VALUES ('529657c5519842349eab2060bd7f5ee5', 2, 0, '2026-04-15 14:06:07');
INSERT INTO `arc_user_token` VALUES ('52edcbff4def40ac91087cea6673bff2', 2, 0, '2026-04-15 16:33:08');
INSERT INTO `arc_user_token` VALUES ('5321d5307d5f484caa0c84bdda3415d6', 2, 0, '2026-04-15 17:20:36');
INSERT INTO `arc_user_token` VALUES ('533ae26407d04b0bab9f0c8f393c1fcc', 2, 0, '2026-04-11 14:10:48');
INSERT INTO `arc_user_token` VALUES ('543df93b25fd4349807047c7e4aa5447', 2, 0, '2026-04-15 11:47:56');
INSERT INTO `arc_user_token` VALUES ('5459fd2cabd44af587db7f689396acca', 2, 0, '2026-04-17 17:49:01');
INSERT INTO `arc_user_token` VALUES ('554c91b94c7f4b84b1c5eb9d875d11d2', 2, 0, '2026-04-14 11:03:27');
INSERT INTO `arc_user_token` VALUES ('569a3b056e794c6cb68d068d72dc11f0', 2, 0, '2026-04-11 14:20:43');
INSERT INTO `arc_user_token` VALUES ('56a307fdf0584396a55a3290c748029e', 2, 0, '2026-04-15 15:22:25');
INSERT INTO `arc_user_token` VALUES ('5943bf864fec409e8c113faaef2f6cd8', 2, 0, '2026-04-15 11:25:06');
INSERT INTO `arc_user_token` VALUES ('596ff806f6b1400dbc47b9140489553d', 2, 0, '2026-04-15 11:24:38');
INSERT INTO `arc_user_token` VALUES ('597849b4e1654d90bda83a526014b6e7', 4, 0, '2026-04-20 09:04:24');
INSERT INTO `arc_user_token` VALUES ('5a2bb823298b4a6a85590064009de9c7', 2, 0, '2026-04-17 14:15:49');
INSERT INTO `arc_user_token` VALUES ('5b5f80ad741d474aa73671ca2b63bb0c', 2, 0, '2026-04-15 17:44:01');
INSERT INTO `arc_user_token` VALUES ('5bf53c9e1f054c0a8ee2cb758b2a03c8', 2, 0, '2026-04-15 15:27:55');
INSERT INTO `arc_user_token` VALUES ('5d782d7c8d7446a7804d68f809cc8395', 2, 0, '2026-04-15 16:19:08');
INSERT INTO `arc_user_token` VALUES ('5ffa5b65f2a9460b9856bbd5ea195ebb', 2, 0, '2026-04-14 09:50:36');
INSERT INTO `arc_user_token` VALUES ('607e5e51ea0647068ad00d0591f06bcf', 2, 0, '2026-04-15 15:53:13');
INSERT INTO `arc_user_token` VALUES ('60a5e86d5ee74a0ea9e55186522c0459', 2, 0, '2026-04-17 10:08:37');
INSERT INTO `arc_user_token` VALUES ('61c025c263e549168b6f75ba939b4475', 2, 0, '2026-04-17 16:57:42');
INSERT INTO `arc_user_token` VALUES ('61f7861995c8418b964cfc07a8c7f27c', 2, 0, '2026-04-17 14:17:59');
INSERT INTO `arc_user_token` VALUES ('6203fb4c46c04e64a64d54a824de4854', 2, 0, '2026-04-15 11:49:20');
INSERT INTO `arc_user_token` VALUES ('62244963acbd4f9a9a4a7c7655455f82', 2, 0, '2026-04-11 16:16:26');
INSERT INTO `arc_user_token` VALUES ('62351955c4314e9580985c39f1d3a5b7', 2, 0, '2026-04-17 14:19:59');
INSERT INTO `arc_user_token` VALUES ('625def27cac44b70b6c16669a19640f7', 2, 0, '2026-04-15 11:37:17');
INSERT INTO `arc_user_token` VALUES ('62c388b365df43f1b341305a56f8be33', 2, 0, '2026-04-17 10:30:02');
INSERT INTO `arc_user_token` VALUES ('64666a23982a4c7eae21db015f7ed9c9', 2, 0, '2026-04-15 15:13:31');
INSERT INTO `arc_user_token` VALUES ('659602103ade46f697d35318c49d2ecd', 2, 0, '2026-04-11 09:40:47');
INSERT INTO `arc_user_token` VALUES ('66f3889e06614d428fa4ca40451873d1', 2, 0, '2026-04-14 16:50:32');
INSERT INTO `arc_user_token` VALUES ('6876819c61d745348d4add388fdacb97', 2, 0, '2026-04-20 10:10:45');
INSERT INTO `arc_user_token` VALUES ('68c96e7447244b8291bf7aedebd28ab6', 2, 0, '2026-04-15 09:49:14');
INSERT INTO `arc_user_token` VALUES ('68f8159ef23d44b9b6f3c8cb48a314fe', 2, 0, '2026-04-17 17:10:14');
INSERT INTO `arc_user_token` VALUES ('69d504ffe4064cc7828c1cf631dc9226', 2, 0, '2026-04-18 22:28:21');
INSERT INTO `arc_user_token` VALUES ('6aea84b74c444a218414191348840ec4', 1, 0, '2026-04-10 18:14:29');
INSERT INTO `arc_user_token` VALUES ('6b7298e8b643451c9c2d00c7755bb033', 2, 0, '2026-04-11 14:11:15');
INSERT INTO `arc_user_token` VALUES ('6c13c4f4e9954083a27f22e06fe7aef3', 2, 0, '2026-04-14 09:27:09');
INSERT INTO `arc_user_token` VALUES ('6d2fee4c00514c0d8a9a0e986d526d2c', 2, 0, '2026-04-16 09:08:26');
INSERT INTO `arc_user_token` VALUES ('6d5a6f78e0034b2fbc06134527b50b9e', 2, 0, '2026-04-11 10:32:27');
INSERT INTO `arc_user_token` VALUES ('6f02b09f620449c799934208d7f426dd', 2, 0, '2026-04-15 11:43:32');
INSERT INTO `arc_user_token` VALUES ('6f373ea78a674e8a90c5c4358ca42a52', 2, 0, '2026-04-11 16:32:08');
INSERT INTO `arc_user_token` VALUES ('6f6c2032d7134245925a5212485e2025', 2, 0, '2026-05-10 15:32:45');
INSERT INTO `arc_user_token` VALUES ('6fe87afd795b4779ae4bbfd84317d910', 2, 0, '2026-04-15 11:23:09');
INSERT INTO `arc_user_token` VALUES ('74e21413379f4558885e98b276734053', 2, 0, '2026-04-15 14:12:06');
INSERT INTO `arc_user_token` VALUES ('7737de83f654492197bacb9ae18264e8', 2, 0, '2026-04-16 10:12:38');
INSERT INTO `arc_user_token` VALUES ('77a547a86d1647128379c1ed58f0fc10', 2, 0, '2026-05-10 15:13:55');
INSERT INTO `arc_user_token` VALUES ('77bbdda9f16a4a31ad3a702520609097', 2, 0, '2026-04-17 17:55:01');
INSERT INTO `arc_user_token` VALUES ('7c041be898054e96b7abd57d809a8ca0', 2, 0, '2026-04-17 17:41:43');
INSERT INTO `arc_user_token` VALUES ('7c65051050b6476c811168029f468754', 2, 0, '2026-04-11 16:02:53');
INSERT INTO `arc_user_token` VALUES ('7d742031126746fa9f36e8b4e0a89fc2', 2, 0, '2026-04-18 22:02:23');
INSERT INTO `arc_user_token` VALUES ('7f137d09471f4e93b453cf8596fff9fb', 2, 0, '2026-04-16 16:49:54');
INSERT INTO `arc_user_token` VALUES ('7f140c0897a446a9a57aef79e3e828d1', 2, 0, '2026-04-15 15:29:31');
INSERT INTO `arc_user_token` VALUES ('7fdf048f905148e899ad9b9e67d2a9f8', 2, 0, '2026-05-10 14:54:16');
INSERT INTO `arc_user_token` VALUES ('80a3d473528f4a62b530ae557b7e9a39', 4, 0, '2026-04-14 15:06:11');
INSERT INTO `arc_user_token` VALUES ('80df9e0d36f944d791cad3add1bbc9c7', 2, 0, '2026-04-15 08:52:03');
INSERT INTO `arc_user_token` VALUES ('81e1477eaf5746f0acff12c0fd3ce8ee', 2, 0, '2026-04-15 10:13:25');
INSERT INTO `arc_user_token` VALUES ('83358050ff3646098e6bd857eb599b9a', 2, 0, '2026-04-15 11:52:51');
INSERT INTO `arc_user_token` VALUES ('8336e23ed4bc4e7f84e83ed454810dbb', 2, 0, '2026-04-15 15:25:35');
INSERT INTO `arc_user_token` VALUES ('8353982708bc44db86fe391919629385', 2, 0, '2026-04-14 10:46:12');
INSERT INTO `arc_user_token` VALUES ('836609b44ec746eb87c93138f239432a', 2, 0, '2026-04-17 11:35:53');
INSERT INTO `arc_user_token` VALUES ('83a633bcab484f4fa6505a0b4820d99a', 2, 0, '2026-04-15 11:39:15');
INSERT INTO `arc_user_token` VALUES ('85258614887d4ec695e9263c8540fd08', 2, 0, '2026-04-15 14:05:41');
INSERT INTO `arc_user_token` VALUES ('85f8216db94144728ee4e6e11f6e899c', 2, 0, '2026-04-16 16:33:15');
INSERT INTO `arc_user_token` VALUES ('86261b596f3a4d48b6c4d28134f50971', 2, 0, '2026-04-16 14:30:16');
INSERT INTO `arc_user_token` VALUES ('8a0bf5797abd4725b177fa8c6ff14fdf', 2, 0, '2026-04-16 17:16:41');
INSERT INTO `arc_user_token` VALUES ('8abbdacae7ee467b9bbd4876c5fc654b', 2, 0, '2026-04-15 11:05:36');
INSERT INTO `arc_user_token` VALUES ('8ae1a632e8da4780b71f824941b97a24', 2, 0, '2026-04-15 11:45:51');
INSERT INTO `arc_user_token` VALUES ('8b0f21804820475c9f1490130ea4e8aa', 2, 0, '2026-04-15 10:08:47');
INSERT INTO `arc_user_token` VALUES ('8b502b807d454293bec48b9343bd6271', 2, 0, '2026-04-17 15:02:43');
INSERT INTO `arc_user_token` VALUES ('8bebce499c824a20b665c604c58af562', 2, 0, '2026-05-10 15:05:19');
INSERT INTO `arc_user_token` VALUES ('8da35f21d29c4a529304722d62e4d0c0', 2, 0, '2026-04-16 09:02:07');
INSERT INTO `arc_user_token` VALUES ('8f39379436194be8a10e227f48ece29d', 2, 0, '2026-04-11 14:01:16');
INSERT INTO `arc_user_token` VALUES ('90d8d4835571447984d1188abd97afaf', 2, 0, '2026-04-11 10:31:29');
INSERT INTO `arc_user_token` VALUES ('9214d461f78b4301b26ba4aca7099b02', 2, 0, '2026-04-22 00:05:10');
INSERT INTO `arc_user_token` VALUES ('934fca87bf6a484fb22fdac76b433187', 2, 0, '2026-04-15 14:54:24');
INSERT INTO `arc_user_token` VALUES ('9399eb6ccc2a441eaccba5d93ab207fb', 2, 0, '2026-04-11 00:05:54');
INSERT INTO `arc_user_token` VALUES ('942cf3550b9847ff9de4e6bf6830abf7', 2, 0, '2026-04-17 11:11:37');
INSERT INTO `arc_user_token` VALUES ('9587a4730f314a3c8f6b25fa4e40ba0e', 2, 0, '2026-04-15 14:33:05');
INSERT INTO `arc_user_token` VALUES ('96adaf3a3a704601963449f46b05379b', 2, 0, '2026-04-17 11:21:20');
INSERT INTO `arc_user_token` VALUES ('96d5bfd13c6541ebb81b209be08b9179', 2, 0, '2026-04-18 22:09:12');
INSERT INTO `arc_user_token` VALUES ('986a3eb6d6574c1a80448ba7c9f7bdcf', 2, 0, '2026-04-17 15:41:45');
INSERT INTO `arc_user_token` VALUES ('9895882f11be472d8bd1d5a22291f353', 2, 0, '2026-04-17 15:37:06');
INSERT INTO `arc_user_token` VALUES ('98b424d37eea42ca8ec027154e5fcb92', 2, 0, '2026-04-11 10:04:09');
INSERT INTO `arc_user_token` VALUES ('98b5996745274d4c992bc29aee51d72c', 2, 0, '2026-04-16 16:39:53');
INSERT INTO `arc_user_token` VALUES ('9910ab9053bb43e6afc1c6d139865b39', 2, 0, '2026-04-15 14:27:52');
INSERT INTO `arc_user_token` VALUES ('9a0053a688d94bb69c1dbf38e1af4405', 2, 0, '2026-04-15 11:46:16');
INSERT INTO `arc_user_token` VALUES ('9b1e69c205614a758b52bf944bf4290c', 2, 0, '2026-04-16 17:09:37');
INSERT INTO `arc_user_token` VALUES ('9ca233e3710549a39cc4c7c2c0af010b', 2, 0, '2026-04-15 11:52:10');
INSERT INTO `arc_user_token` VALUES ('9d0b7d172c5441238a1427f6a2e52b0f', 2, 0, '2026-04-15 11:25:43');
INSERT INTO `arc_user_token` VALUES ('9e3600ce2175464bb5125006634c47a2', 2, 0, '2026-04-13 09:17:35');
INSERT INTO `arc_user_token` VALUES ('9e997e3880424782aa9a68312826028d', 2, 0, '2026-04-15 11:21:01');
INSERT INTO `arc_user_token` VALUES ('9fb871eda63340f0a5fc8414c4281d1a', 2, 0, '2026-04-15 11:10:41');
INSERT INTO `arc_user_token` VALUES ('a0cad0043ed34ecf95a6cc6935c5d4d9', 2, 0, '2026-04-15 11:45:30');
INSERT INTO `arc_user_token` VALUES ('a10ae1e0d1374ed0a4aebee52705d849', 2, 0, '2026-04-20 09:01:31');
INSERT INTO `arc_user_token` VALUES ('a2b87997c9ed4b58aca0697f40d9e74c', 2, 0, '2026-04-14 09:55:41');
INSERT INTO `arc_user_token` VALUES ('a47c2949b4ae45c886d7a4ea979dc838', 2, 0, '2026-05-10 17:11:14');
INSERT INTO `arc_user_token` VALUES ('a5c8bcdd7286474cab80b8304f958cbe', 2, 0, '2026-04-15 17:19:41');
INSERT INTO `arc_user_token` VALUES ('a73d7b7320b141b3822d2701e0cd976a', 2, 0, '2026-04-11 14:18:03');
INSERT INTO `arc_user_token` VALUES ('a7bbb7205fba4860af6ddb0c9f83ceec', 2, 0, '2026-04-20 10:03:07');
INSERT INTO `arc_user_token` VALUES ('a869e3b0e7e1495b80531a22fc233628', 2, 0, '2026-04-15 09:44:59');
INSERT INTO `arc_user_token` VALUES ('aabf02cad4914dc29791b3136ff915e5', 2, 0, '2026-04-14 10:32:15');
INSERT INTO `arc_user_token` VALUES ('aaf6e91abb4f426b83cbdebff3486f00', 2, 0, '2026-04-15 10:20:03');
INSERT INTO `arc_user_token` VALUES ('ac778d63e1854c86838191e959407b26', 2, 0, '2026-04-17 10:09:10');
INSERT INTO `arc_user_token` VALUES ('ad07882cdc094c96bb463a93432b1904', 2, 0, '2026-04-18 21:55:11');
INSERT INTO `arc_user_token` VALUES ('ad4378ec99ae4509956b90d947924496', 2, 0, '2026-04-14 10:07:17');
INSERT INTO `arc_user_token` VALUES ('ada08d61b0ef41d5a88e2318f93735ad', 2, 0, '2026-04-15 15:03:10');
INSERT INTO `arc_user_token` VALUES ('ade112a7e9504fcca5fac222301dcde6', 2, 0, '2026-04-16 10:09:22');
INSERT INTO `arc_user_token` VALUES ('ae6bb97d98c948db839580adac0f6922', 2, 0, '2026-04-15 09:49:50');
INSERT INTO `arc_user_token` VALUES ('af9ef6acd0ed402e9bf5826e0ac488f4', 2, 0, '2026-04-13 09:18:05');
INSERT INTO `arc_user_token` VALUES ('afbeeeaa4f724b9f94d20a0336b4c324', 4, 0, '2026-04-14 15:00:27');
INSERT INTO `arc_user_token` VALUES ('b05460a3cb9f481187740543aee5a384', 2, 0, '2026-04-14 10:29:56');
INSERT INTO `arc_user_token` VALUES ('b06b14f327024c079fb8bdb0241e9bf6', 2, 0, '2026-04-16 10:13:50');
INSERT INTO `arc_user_token` VALUES ('b0be721683214000bb652414d578333d', 2, 0, '2026-04-15 11:33:47');
INSERT INTO `arc_user_token` VALUES ('b0dcdf487a894f27a9de71b53796f0ed', 2, 0, '2026-04-20 10:30:52');
INSERT INTO `arc_user_token` VALUES ('b1b935170d3c4a5cb87588035ef4840a', 2, 0, '2026-04-15 11:07:47');
INSERT INTO `arc_user_token` VALUES ('b26f995643f0440fbf86e95ba102315d', 2, 0, '2026-04-15 11:59:34');
INSERT INTO `arc_user_token` VALUES ('b2e11ac62dcb4814b1bce4db551e3b1f', 2, 0, '2026-04-13 18:08:31');
INSERT INTO `arc_user_token` VALUES ('b35dfc224f8044c9a62e180335245923', 2, 0, '2026-04-15 17:54:34');
INSERT INTO `arc_user_token` VALUES ('b36c1606396c483a9f678e0cfbc19fb0', 2, 0, '2026-04-11 14:30:06');
INSERT INTO `arc_user_token` VALUES ('b68fb7a2f3b54e92a5bb5340ab74b798', 2, 0, '2026-04-17 17:24:04');
INSERT INTO `arc_user_token` VALUES ('b6c32500b5344e5e8c21b7ca29ff9b86', 2, 0, '2026-04-18 22:32:23');
INSERT INTO `arc_user_token` VALUES ('b7838e76ad654abb87368e944436d93c', 2, 0, '2026-04-15 10:16:33');
INSERT INTO `arc_user_token` VALUES ('b80df558d3734fb4ab47b421e537536f', 2, 0, '2026-04-15 16:22:15');
INSERT INTO `arc_user_token` VALUES ('b87cc79e8da440febbbd7945ce85db09', 2, 0, '2026-04-15 16:14:49');
INSERT INTO `arc_user_token` VALUES ('b901e783e83e4f3c8011abb3efc6f9e2', 2, 0, '2026-04-16 16:01:22');
INSERT INTO `arc_user_token` VALUES ('b96b3f3537e640e881de3ade5a678300', 2, 0, '2026-04-15 15:18:49');
INSERT INTO `arc_user_token` VALUES ('ba18ad6d61664220952cac974c5edd1a', 2, 0, '2026-04-15 14:33:36');
INSERT INTO `arc_user_token` VALUES ('ba33219f4de64b1286c271d44e7e1713', 2, 0, '2026-04-17 11:04:18');
INSERT INTO `arc_user_token` VALUES ('ba4138c5c2dd4ad3b65e3e7f8a81956b', 2, 0, '2026-04-15 11:49:43');
INSERT INTO `arc_user_token` VALUES ('bb410c2a5512488aaba097c70820958f', 2, 0, '2026-04-15 17:47:29');
INSERT INTO `arc_user_token` VALUES ('bb4a9f04db614bc8bbbd75f611689685', 2, 0, '2026-04-15 11:33:25');
INSERT INTO `arc_user_token` VALUES ('bdaa0ac998744457902d6b9311ef6fd9', 2, 0, '2026-04-11 09:22:10');
INSERT INTO `arc_user_token` VALUES ('be79bf2a661948afa324e3e471474ff4', 2, 0, '2026-04-16 14:27:40');
INSERT INTO `arc_user_token` VALUES ('bf597d7ee24d4be299580210be9bc823', 2, 0, '2026-04-13 08:57:59');
INSERT INTO `arc_user_token` VALUES ('c33b1c311963400eb5c19b2cdba3139c', 2, 0, '2026-04-14 10:34:51');
INSERT INTO `arc_user_token` VALUES ('c3c124a424ac47febdc98090c7924539', 2, 0, '2026-04-15 16:38:54');
INSERT INTO `arc_user_token` VALUES ('c655618693d14686b12ce20b7a140f9b', 2, 0, '2026-05-10 14:43:22');
INSERT INTO `arc_user_token` VALUES ('c6c8c60b064b4f2c9a303356c5799579', 2, 0, '2026-04-15 14:23:44');
INSERT INTO `arc_user_token` VALUES ('c85af0eb994747438c1228859a65fcc4', 2, 0, '2026-04-15 09:27:59');
INSERT INTO `arc_user_token` VALUES ('ca13997c365d4af58e98220daeed8959', 2, 0, '2026-05-10 15:04:17');
INSERT INTO `arc_user_token` VALUES ('cae107aefa2c4a8d81915a5462d6014b', 2, 0, '2026-04-15 10:30:51');
INSERT INTO `arc_user_token` VALUES ('cae6054bb02f4f47a940291c1d70b0a9', 2, 0, '2026-04-15 09:55:16');
INSERT INTO `arc_user_token` VALUES ('cc312c7861d44601b387696147391fbb', 2, 0, '2026-04-10 23:45:06');
INSERT INTO `arc_user_token` VALUES ('cca4287abb2a4a089fdfd662e2c9d33e', 2, 0, '2026-04-20 10:23:46');
INSERT INTO `arc_user_token` VALUES ('ccc378943c5246eaaf9f8c7705b039e1', 2, 0, '2026-04-17 15:38:30');
INSERT INTO `arc_user_token` VALUES ('cf1adc2aa0224b82b1b2602d669ea666', 2, 0, '2026-05-10 14:39:58');
INSERT INTO `arc_user_token` VALUES ('d0a5c2cf57624328b40ada00af3b0b4a', 4, 0, '2026-05-10 11:17:16');
INSERT INTO `arc_user_token` VALUES ('d20272646a7943eda60ff5537135b04d', 2, 0, '2026-04-15 14:47:56');
INSERT INTO `arc_user_token` VALUES ('d2289ae6bffb46e291ccfb50555e0b68', 2, 0, '2026-04-18 22:11:09');
INSERT INTO `arc_user_token` VALUES ('d22e02dec8d94039a98d632141af8a60', 2, 0, '2026-04-15 11:43:56');
INSERT INTO `arc_user_token` VALUES ('d2847144eb7a4635ac115296b5236838', 2, 0, '2026-04-15 16:07:42');
INSERT INTO `arc_user_token` VALUES ('d35629c4650f4934a4d8a16b6b6bf3f0', 2, 0, '2026-04-15 14:50:01');
INSERT INTO `arc_user_token` VALUES ('d3fa5f6e4d9844c3b9c08e4a67a8a187', 2, 0, '2026-04-15 15:35:05');
INSERT INTO `arc_user_token` VALUES ('d57b554fb8b24bb590802b259484c222', 2, 0, '2026-04-15 17:36:12');
INSERT INTO `arc_user_token` VALUES ('d5cd99cf34b745a0869acec8552eef12', 2, 0, '2026-05-10 14:47:24');
INSERT INTO `arc_user_token` VALUES ('d7d716e63c56446399ed24a60c21ff4a', 2, 0, '2026-04-15 11:38:43');
INSERT INTO `arc_user_token` VALUES ('d9b1e643138146e1b6bdb7673ab88b0e', 2, 0, '2026-04-14 17:24:19');
INSERT INTO `arc_user_token` VALUES ('d9fbb8ef28cb49e3a44d17a8c076a1dc', 2, 0, '2026-04-15 11:34:31');
INSERT INTO `arc_user_token` VALUES ('daee019900d641e7b64617dbfa986a73', 2, 0, '2026-04-15 11:26:28');
INSERT INTO `arc_user_token` VALUES ('dbd7231a459143e39efff107a749860d', 2, 0, '2026-04-15 17:28:35');
INSERT INTO `arc_user_token` VALUES ('dc1df8953b254195b175fbbf1d679949', 2, 0, '2026-04-15 11:48:44');
INSERT INTO `arc_user_token` VALUES ('dc44b8b2b18848cfa5c8c027e90e0dce', 2, 0, '2026-04-18 21:49:38');
INSERT INTO `arc_user_token` VALUES ('dcb60539bbb14f2cb12d941f4e5b357c', 2, 0, '2026-04-17 14:14:05');
INSERT INTO `arc_user_token` VALUES ('dcd44cb8c0ee45e4ac9de8ff2ba3b316', 2, 0, '2026-04-20 10:05:14');
INSERT INTO `arc_user_token` VALUES ('df8846a0aa1e422c9b7565d70891903b', 2, 0, '2026-04-14 09:06:20');
INSERT INTO `arc_user_token` VALUES ('dfb0a1c20f5c433e881f3d588dd16533', 2, 0, '2026-04-14 09:53:36');
INSERT INTO `arc_user_token` VALUES ('dfe10e4dc00d4949a34d5a48a53fbd99', 2, 0, '2026-04-17 17:03:14');
INSERT INTO `arc_user_token` VALUES ('e00f5068ad5849d29a114aedadad02c1', 2, 0, '2026-04-15 11:47:36');
INSERT INTO `arc_user_token` VALUES ('e085ee01a8f442129857380a195ad6fc', 2, 0, '2026-04-11 00:09:23');
INSERT INTO `arc_user_token` VALUES ('e0ddf02185524a459627b17bf20a2133', 2, 0, '2026-04-15 15:00:20');
INSERT INTO `arc_user_token` VALUES ('e1ab53e74d744afba4ce5d2876ee9aa3', 2, 0, '2026-04-11 10:28:09');
INSERT INTO `arc_user_token` VALUES ('e1cd18dd2ae847deb060d70441cade05', 2, 0, '2026-04-11 14:32:43');
INSERT INTO `arc_user_token` VALUES ('e4026de2c4ca4e42b87c2a2c70649d75', 2, 0, '2026-04-15 11:22:52');
INSERT INTO `arc_user_token` VALUES ('e42f0778a6a94453a2d342743d50f7d2', 2, 0, '2026-04-15 16:13:55');
INSERT INTO `arc_user_token` VALUES ('e57c728cfa8e4306be83dd1bf299473e', 2, 0, '2026-04-15 17:24:45');
INSERT INTO `arc_user_token` VALUES ('e8b28e76407e4afd87f845305159d424', 2, 0, '2026-04-20 10:18:25');
INSERT INTO `arc_user_token` VALUES ('e8f7aa00d4584d33ab0337bfc2bd9b2b', 2, 0, '2026-04-15 11:38:05');
INSERT INTO `arc_user_token` VALUES ('eac3f0bf1ed94ed5aee2bf6e19ac2113', 2, 0, '2026-04-15 11:37:49');
INSERT INTO `arc_user_token` VALUES ('eb20bc815c5a4d059cedd802c0eb1217', 2, 0, '2026-05-10 14:00:23');
INSERT INTO `arc_user_token` VALUES ('eb85174ee46c436c9be277e7f96ed266', 2, 0, '2026-04-16 14:15:55');
INSERT INTO `arc_user_token` VALUES ('ec35ea4a9bc84285a3ab101565da9389', 2, 0, '2026-04-15 16:11:07');
INSERT INTO `arc_user_token` VALUES ('ecc7176c9ebe46409ef0a8656871b77d', 2, 0, '2026-04-20 09:14:54');
INSERT INTO `arc_user_token` VALUES ('ed5c838e5fe44580bc55ee2e726dad2a', 2, 0, '2026-04-17 17:45:58');
INSERT INTO `arc_user_token` VALUES ('edddecca205a48468c97e119913a29ec', 2, 0, '2026-04-15 17:25:35');
INSERT INTO `arc_user_token` VALUES ('ef3848dc88d64239abf9b059a86cca81', 2, 0, '2026-04-16 14:33:38');
INSERT INTO `arc_user_token` VALUES ('efd39e8988d34069a177364bf465ee81', 2, 0, '2026-04-15 15:12:55');
INSERT INTO `arc_user_token` VALUES ('f0046a068e824b2e8c0792e9a3a98667', 2, 0, '2026-04-17 09:34:17');
INSERT INTO `arc_user_token` VALUES ('f2da88cee6e74428bf51a4332483cccd', 2, 0, '2026-04-15 11:42:58');
INSERT INTO `arc_user_token` VALUES ('f365112178a041429c7fba6992f895c4', 2, 0, '2026-04-15 14:16:59');
INSERT INTO `arc_user_token` VALUES ('f37a28f394594307ad6accd12253fa2a', 2, 0, '2026-04-15 11:01:24');
INSERT INTO `arc_user_token` VALUES ('f38ddf472ad34b89a1acb9ebc4e8cf6a', 2, 0, '2026-04-15 15:30:14');
INSERT INTO `arc_user_token` VALUES ('f3b85c05e0c54ab085024f7aadaf05ca', 2, 0, '2026-04-11 11:55:53');
INSERT INTO `arc_user_token` VALUES ('f5ac6b503fb14ccfbf082d1df122648a', 2, 0, '2026-04-15 11:23:52');
INSERT INTO `arc_user_token` VALUES ('f5cd96a077ac4f70be1936ea233d6ee6', 2, 0, '2026-04-15 11:23:32');
INSERT INTO `arc_user_token` VALUES ('f637573cc5a44e599d7d5edecabfb189', 2, 0, '2026-04-11 09:41:10');
INSERT INTO `arc_user_token` VALUES ('f68ffa2b8ca2479baf7cfc21e9d55cd4', 2, 0, '2026-04-15 11:51:45');
INSERT INTO `arc_user_token` VALUES ('f89b3dc93aaa4fbda2cf30b0a9728f1a', 2, 0, '2026-04-15 14:23:55');
INSERT INTO `arc_user_token` VALUES ('f8b98bfe714b495192fba30d1e14920b', 2, 0, '2026-04-11 14:26:12');
INSERT INTO `arc_user_token` VALUES ('f8c59ca242534ff182db5161d960385b', 2, 0, '2026-04-11 11:20:36');
INSERT INTO `arc_user_token` VALUES ('f9763b1a12e14ef9aad816258d8c1962', 2, 0, '2026-04-15 17:32:24');
INSERT INTO `arc_user_token` VALUES ('fa658285e648499c9ef3a4692eecc7eb', 2, 0, '2026-04-15 15:47:00');
INSERT INTO `arc_user_token` VALUES ('facd1a7019c0448f8aa10cb2fe2471e2', 2, 0, '2026-05-10 13:52:37');
INSERT INTO `arc_user_token` VALUES ('fbff7ea275f54a04910c520befc37d46', 2, 0, '2026-04-17 17:54:34');
INSERT INTO `arc_user_token` VALUES ('fd35799446084863bec990784a7bea41', 2, 0, '2026-04-11 14:06:59');
INSERT INTO `arc_user_token` VALUES ('fdaba2f156214a618e1c3fc21e38094f', 2, 0, '2026-05-10 14:48:58');

-- ----------------------------
-- Table structure for arc_vip_package
-- ----------------------------
DROP TABLE IF EXISTS `arc_vip_package`;
CREATE TABLE `arc_vip_package`  (
  `id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '',
  `price` decimal(10, 2) NOT NULL,
  `days` int(0) UNSIGNED NOT NULL DEFAULT 0 COMMENT '直接赠送天数',
  `months` int(0) UNSIGNED NOT NULL DEFAULT 0 COMMENT '若 days=0 可用 months*30',
  `sort` int(0) NOT NULL DEFAULT 0,
  `status` tinyint(0) NOT NULL DEFAULT 1,
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'VIP套餐' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of arc_vip_package
-- ----------------------------
INSERT INTO `arc_vip_package` VALUES (1, '月卡', 18.00, 30, 0, 1, 1, '2026-04-11 10:03:24', '2026-04-17 10:10:08');
INSERT INTO `arc_vip_package` VALUES (2, '季卡', 48.00, 90, 0, 2, 1, '2026-04-11 10:03:24', '2026-04-17 09:57:53');
INSERT INTO `arc_vip_package` VALUES (3, '年卡', 168.00, 365, 0, 3, 1, '2026-04-11 10:03:24', '2026-04-14 10:45:02');

SET FOREIGN_KEY_CHECKS = 1;
