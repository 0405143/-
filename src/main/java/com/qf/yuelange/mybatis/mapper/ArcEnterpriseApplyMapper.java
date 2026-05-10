package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcEnterpriseApplyEntity;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

@Mapper
public interface ArcEnterpriseApplyMapper {

    @Select("SELECT id, user_id AS userId, enterprise_id AS enterpriseId, realname, mobile, position, status, "
            + "create_time AS createTime, update_time AS updateTime FROM arc_enterprise_apply WHERE user_id = #{userId} LIMIT 1")
    ArcEnterpriseApplyEntity selectByUserId(@Param("userId") long userId);

    @Select("SELECT id, user_id AS userId, enterprise_id AS enterpriseId, realname, mobile, position, status, "
            + "create_time AS createTime, update_time AS updateTime FROM arc_enterprise_apply WHERE id = #{id} LIMIT 1")
    ArcEnterpriseApplyEntity selectById(@Param("id") long id);

    @Select("SELECT a.id, a.user_id AS userId, u.nickname AS userNickname, a.enterprise_id AS enterpriseId, "
            + "COALESCE(e.name, '') AS enterpriseName, a.realname, a.mobile, a.position, a.status, "
            + "a.create_time AS createTime, a.update_time AS updateTime "
            + "FROM arc_enterprise_apply a "
            + "LEFT JOIN arc_user u ON u.id = a.user_id "
            + "LEFT JOIN arc_enterprise e ON e.id = a.enterprise_id "
            + "ORDER BY a.status ASC, a.update_time DESC")
    List<Map<String, Object>> selectAdminList();

    @Insert("INSERT INTO arc_enterprise_apply (user_id, enterprise_id, realname, mobile, position, status) "
            + "VALUES (#{userId}, #{enterpriseId}, #{realname}, #{mobile}, #{position}, 0)")
    int insert(@Param("userId") long userId, @Param("enterpriseId") long enterpriseId,
               @Param("realname") String realname, @Param("mobile") String mobile, @Param("position") String position);

    @Update("UPDATE arc_enterprise_apply SET enterprise_id = #{enterpriseId}, realname = #{realname}, mobile = #{mobile}, "
            + "position = #{position}, status = 0, update_time = CURRENT_TIMESTAMP WHERE user_id = #{userId}")
    int updateByUserId(@Param("userId") long userId, @Param("enterpriseId") long enterpriseId,
                       @Param("realname") String realname, @Param("mobile") String mobile, @Param("position") String position);

    @Update("UPDATE arc_enterprise_apply SET status = #{status}, update_time = CURRENT_TIMESTAMP WHERE id = #{id}")
    int updateStatusById(@Param("id") long id, @Param("status") int status);
    
    @Select("SELECT enterprise_id FROM arc_enterprise_apply WHERE user_id = #{userId} AND status = 1 LIMIT 1")
    Long selectApprovedEnterpriseId(@Param("userId") long userId);
}
