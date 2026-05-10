package com.qf.yuelange.mybatis.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
public interface ArcOrderBookMapper {

    @Select("SELECT COUNT(*) FROM arc_order_book WHERE user_id = #{userId} AND book_id = #{bookId} AND pay_status = 1")
    int countPaid(@Param("userId") long userId, @Param("bookId") long bookId);

    @Insert("INSERT INTO arc_order_book (order_no, user_id, book_id, amount, pay_status, pay_time) "
            + "VALUES (#{orderNo}, #{userId}, #{bookId}, #{amount}, #{payStatus}, NOW())")
    int insert(@Param("orderNo") String orderNo, @Param("userId") long userId, @Param("bookId") long bookId,
               @Param("amount") BigDecimal amount, @Param("payStatus") int payStatus);

    @Select("SELECT o.order_no AS order_no, o.book_id AS book_id, o.amount AS amount, o.pay_time AS pay_time, "
            + "b.title AS title, b.display_title AS display_title, b.author AS author, b.cover AS cover, b.price AS list_price "
            + "FROM arc_order_book o INNER JOIN arc_book b ON b.id = o.book_id "
            + "WHERE o.user_id = #{userId} AND o.pay_status = 1 ORDER BY o.pay_time DESC, o.id DESC")
    List<Map<String, Object>> selectPaidRowsByUserId(@Param("userId") long userId);
}
