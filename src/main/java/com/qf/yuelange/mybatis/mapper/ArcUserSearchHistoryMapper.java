package com.qf.yuelange.mybatis.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArcUserSearchHistoryMapper {

    @Insert("INSERT INTO arc_user_search_history (user_id, keyword) VALUES (#{userId}, #{keyword})")
    int insert(@Param("userId") long userId, @Param("keyword") String keyword);

    @Select("SELECT keyword FROM arc_user_search_history WHERE user_id = #{userId} ORDER BY create_time DESC LIMIT 30")
    List<String> selectRecentKeywords(@Param("userId") long userId);

    @Delete("DELETE FROM arc_user_search_history WHERE user_id = #{userId}")
    int deleteByUserId(@Param("userId") long userId);
}
