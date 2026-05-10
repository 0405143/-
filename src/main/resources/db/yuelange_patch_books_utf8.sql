-- 修正图书 4–9 中文乱码，并重建对应分页（建议用 cmd 重定向执行，勿用 PowerShell 管道喂给 mysql）
SET NAMES utf8mb4;

UPDATE arc_book SET category_id=1, title='企业归档合规指南', display_title='企业归档合规指南', intro='合规要点与流程说明', display_intro='合规要点与流程说明', cover='/archive/liebiao.png', price=45.00, read_count=95, author='王五', total_pages=20, max_readable_page=8, can_read_full=0, status=1 WHERE id=4;
UPDATE arc_book SET category_id=2, title='海量档案检索实践', display_title='海量档案检索实践', intro='检索策略与性能优化', display_intro='检索策略与性能优化', cover='/archive/liebiao2.png', price=68.00, read_count=72, author='赵六', total_pages=16, max_readable_page=4, can_read_full=0, status=1 WHERE id=5;
UPDATE arc_book SET category_id=3, title='微服务架构手记', display_title='微服务架构手记', intro='拆分与治理案例', display_intro='拆分与治理案例', cover='/archive/liebiao.png', price=29.90, read_count=310, author='周七', total_pages=10, max_readable_page=4, can_read_full=0, status=1 WHERE id=6;
UPDATE arc_book SET category_id=1, title='文书档案整理实务', display_title='文书档案整理实务', intro='组卷、编目与保管期限表应用', display_intro='组卷、编目与保管期限表应用', cover='/archive/liebiao2.png', price=36.00, read_count=58, author='钱八', total_pages=14, max_readable_page=5, can_read_full=0, status=1 WHERE id=7;
UPDATE arc_book SET category_id=2, title='元数据与著录规范入门', display_title='元数据与著录规范入门', intro='字段设计、互操作与校验', display_intro='字段设计、互操作与校验', cover='/archive/liebiao.png', price=49.50, read_count=33, author='孙九', total_pages=12, max_readable_page=3, can_read_full=0, status=1 WHERE id=8;
UPDATE arc_book SET category_id=3, title='开放档案与利用服务', display_title='开放档案与利用服务', intro='鉴定、脱敏与查阅流程', display_intro='鉴定、脱敏与查阅流程', cover='/archive/liebiao2.png', price=0.00, read_count=188, author='吴十', total_pages=8, max_readable_page=8, can_read_full=1, status=1 WHERE id=9;

DELETE FROM arc_book_page WHERE book_id BETWEEN 4 AND 9;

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
