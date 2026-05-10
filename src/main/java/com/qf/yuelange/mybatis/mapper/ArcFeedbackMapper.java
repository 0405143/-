package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcFeedbackEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArcFeedbackMapper {

    @Insert("INSERT INTO arc_feedback (user_id, content, images) VALUES (#{userId}, #{content}, #{images})")
    int insert(@Param("userId") Long userId, @Param("content") String content, @Param("images") String images);

    @Select("SELECT COUNT(*) FROM arc_feedback")
    long countAll();

    @Select("SELECT id, user_id AS userId, content, images, create_time AS createTime FROM arc_feedback "
            + "ORDER BY id DESC LIMIT #{limit} OFFSET #{offset}")
    List<ArcFeedbackEntity> selectPage(@Param("offset") int offset, @Param("limit") int limit);

    @Delete("DELETE FROM arc_feedback WHERE id = #{id}")
    int deleteById(@Param("id") long id);
}
