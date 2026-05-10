package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcUserEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ArcUserMapper {

    @Select("SELECT id, openid, unionid, nickname, avatar, lang, vip_expire_time AS vipExpireTime, "
            + "login_account AS loginAccount, password_hash AS passwordHash, status, create_time AS createTime, "
            + "update_time AS updateTime FROM arc_user WHERE id = #{id}")
    ArcUserEntity selectById(@Param("id") long id);

    @Select("SELECT id, openid, unionid, nickname, avatar, lang, vip_expire_time AS vipExpireTime, "
            + "login_account AS loginAccount, password_hash AS passwordHash, status, create_time AS createTime, "
            + "update_time AS updateTime FROM arc_user WHERE openid = #{openid} LIMIT 1")
    ArcUserEntity selectByOpenid(@Param("openid") String openid);

    @Select("SELECT id, openid, unionid, nickname, avatar, lang, vip_expire_time AS vipExpireTime, "
            + "login_account AS loginAccount, password_hash AS passwordHash, status, create_time AS createTime, "
            + "update_time AS updateTime FROM arc_user WHERE login_account = #{account} LIMIT 1")
    ArcUserEntity selectByLoginAccount(@Param("account") String account);

    @Insert("INSERT INTO arc_user (openid, unionid, nickname, avatar, lang, vip_expire_time, login_account, password_hash, status) "
            + "VALUES (#{openid}, #{unionid}, #{nickname}, #{avatar}, #{lang}, #{vipExpireTime}, #{loginAccount}, #{passwordHash}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ArcUserEntity row);

    @Update("UPDATE arc_user SET nickname = #{nickname}, avatar = #{avatar}, lang = #{lang}, openid = #{openid}, "
            + "vip_expire_time = #{vipExpireTime}, update_time = CURRENT_TIMESTAMP WHERE id = #{id}")
    int updateById(ArcUserEntity row);

    @Update("UPDATE arc_user SET vip_expire_time = #{vip}, update_time = CURRENT_TIMESTAMP WHERE id = #{id}")
    int updateVipExpire(@Param("id") long id, @Param("vip") long vipExpireSeconds);

    @Select("SELECT COUNT(*) FROM arc_user")
    long countAll();

    @Select("SELECT id, openid, unionid, nickname, avatar, lang, vip_expire_time AS vipExpireTime, "
            + "login_account AS loginAccount, password_hash AS passwordHash, status, create_time AS createTime, "
            + "update_time AS updateTime FROM arc_user ORDER BY id DESC LIMIT #{limit} OFFSET #{offset}")
    List<ArcUserEntity> selectPage(@Param("offset") int offset, @Param("limit") int limit);

    @Delete("DELETE FROM arc_user WHERE id = #{id}")
    int deleteById(@Param("id") long id);
}
