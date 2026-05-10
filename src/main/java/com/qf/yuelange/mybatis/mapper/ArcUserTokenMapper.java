package com.qf.yuelange.mybatis.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface ArcUserTokenMapper {

    /**
     * expire_time=0 表示永不过期；否则为 Unix 秒，需大于当前时间。
     */
    @Select("SELECT user_id FROM arc_user_token WHERE token = #{token} "
            + "AND (expire_time IS NULL OR expire_time = 0 OR expire_time > UNIX_TIMESTAMP()) LIMIT 1")
    Long selectUserIdByToken(@Param("token") String token);

    @Insert("INSERT INTO arc_user_token (token, user_id, expire_time) VALUES (#{token}, #{userId}, #{expireTime})")
    int insert(@Param("token") String token, @Param("userId") long userId, @Param("expireTime") long expireTime);

    @Update("UPDATE arc_user_token SET expire_time = #{expireTime} WHERE token = #{token}")
    int updateExpireTime(@Param("token") String token, @Param("expireTime") long expireTime);

    @Delete("DELETE FROM arc_user_token WHERE user_id = #{userId}")
    int deleteByUserId(@Param("userId") long userId);
}
