package com.qf.yuelange.mybatis.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface ArcUserFavoriteMapper {

    @Select("SELECT b.id AS book_id, b.title, b.cover, b.read_count AS read_count "
            + "FROM arc_user_favorite f JOIN arc_book b ON b.id = f.book_id WHERE f.user_id = #{userId} ORDER BY f.create_time DESC")
    List<Map<String, Object>> selectRowsByUserId(@Param("userId") long userId);

    @Select("SELECT COUNT(*) FROM arc_user_favorite WHERE user_id = #{userId} AND book_id = #{bookId}")
    int count(@Param("userId") long userId, @Param("bookId") long bookId);

    @Insert("INSERT IGNORE INTO arc_user_favorite (user_id, book_id) VALUES (#{userId}, #{bookId})")
    int insert(@Param("userId") long userId, @Param("bookId") long bookId);

    @Delete("DELETE FROM arc_user_favorite WHERE user_id = #{userId} AND book_id = #{bookId}")
    int delete(@Param("userId") long userId, @Param("bookId") long bookId);
}
