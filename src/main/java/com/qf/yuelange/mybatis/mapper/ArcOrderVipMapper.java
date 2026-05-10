package com.qf.yuelange.mybatis.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

@Mapper
public interface ArcOrderVipMapper {

    @Insert("INSERT INTO arc_order_vip (order_no, user_id, package_id, days_granted, amount, pay_status, pay_time) "
            + "VALUES (#{orderNo}, #{userId}, #{packageId}, #{daysGranted}, #{amount}, #{payStatus}, NOW())")
    int insert(@Param("orderNo") String orderNo, @Param("userId") long userId, @Param("packageId") int packageId,
               @Param("daysGranted") int daysGranted, @Param("amount") BigDecimal amount, @Param("payStatus") int payStatus);
}
