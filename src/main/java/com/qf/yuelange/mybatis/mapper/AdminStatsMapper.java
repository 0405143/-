package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.archive.admin.AdminStatItem;
import com.qf.yuelange.archive.admin.AdminStatsOverview;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface AdminStatsMapper {

    @Select("SELECT "
            + "(SELECT COUNT(*) FROM arc_book) AS bookTotal, "
            + "(SELECT COUNT(*) FROM arc_book WHERE status = 1) AS bookOnline, "
            + "(SELECT COUNT(*) FROM arc_user) AS userTotal, "
            + "(SELECT COUNT(*) FROM arc_user WHERE update_time >= DATE_SUB(NOW(), INTERVAL 7 DAY)) AS userActive7d, "
            + "(SELECT COUNT(*) FROM arc_user WHERE DATE(create_time) = CURDATE()) AS userNewToday, "
            + "(SELECT COUNT(*) FROM arc_book_category) AS categoryTotal, "
            + "(SELECT COUNT(*) FROM arc_reading_banner) AS bannerTotal, "
            + "(SELECT COUNT(*) FROM arc_reading_banner WHERE status = 1) AS bannerOnline, "
            + "(SELECT COUNT(*) FROM arc_feedback) AS feedbackTotal, "
            + "(SELECT COUNT(*) FROM arc_user_bookshelf) AS bookshelfRows, "
            + "(SELECT COUNT(DISTINCT user_id) FROM arc_user_bookshelf) AS bookshelfUsers, "
            + "(SELECT COUNT(*) FROM arc_user_favorite) AS favoriteRows, "
            + "(SELECT COUNT(DISTINCT user_id) FROM arc_user_favorite) AS favoriteUsers, "
            + "(SELECT COUNT(*) FROM arc_order_book WHERE pay_status = 1) AS bookOrderPaid, "
            + "(SELECT COUNT(*) FROM arc_order_vip WHERE pay_status = 1) AS vipOrderPaid, "
            + "(SELECT COUNT(DISTINCT user_id) FROM arc_user_token) AS usersWithSession "
            + "FROM DUAL")
    AdminStatsOverview selectOverview();

    @Select("SELECT COUNT(*) FROM arc_order_book WHERE pay_status = 1")
    long countBookOrderPaid();

    @Select("SELECT MAX(COALESCE(NULLIF(TRIM(b.display_title), ''), NULLIF(TRIM(b.title), ''), "
            + "CONCAT('图书#', o.book_id))) AS name, COUNT(*) AS `value` "
            + "FROM arc_order_book o INNER JOIN arc_book b ON b.id = o.book_id WHERE o.pay_status = 1 "
            + "GROUP BY o.book_id ORDER BY COUNT(*) DESC LIMIT 8")
    List<AdminStatItem> selectBookPaidByBookTop();

    @Select("SELECT COUNT(*) FROM arc_order_vip WHERE pay_status = 1")
    long countVipOrderPaid();

    @Select("SELECT MAX(COALESCE(NULLIF(TRIM(p.name), ''), CONCAT('套餐#', o.package_id))) AS name, "
            + "COUNT(*) AS `value` FROM arc_order_vip o "
            + "INNER JOIN arc_vip_package p ON p.id = o.package_id WHERE o.pay_status = 1 "
            + "GROUP BY o.package_id ORDER BY COUNT(*) DESC LIMIT 8")
    List<AdminStatItem> selectVipPaidByPackageTop();

    @Select("SELECT DATE_FORMAT(create_time, '%Y-%m-%d') AS name, COUNT(*) AS `value` FROM arc_user "
            + "WHERE create_time >= DATE_SUB(CURDATE(), INTERVAL 6 DAY) "
            + "GROUP BY DATE_FORMAT(create_time, '%Y-%m-%d') "
            + "ORDER BY name")
    List<AdminStatItem> selectUserRegistByDay();

    @Select("SELECT c.name AS name, COUNT(b.id) AS `value` FROM arc_book_category c LEFT JOIN arc_book b ON b.category_id IN (SELECT id FROM arc_book_category WHERE id = c.id OR pid = c.id) WHERE c.pid = 0 GROUP BY c.id, c.name ORDER BY `value` DESC LIMIT 12")
    List<AdminStatItem> selectCategoryBookBar();
}
