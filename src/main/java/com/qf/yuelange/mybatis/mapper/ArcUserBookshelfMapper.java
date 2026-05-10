package com.qf.yuelange.mybatis.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface ArcUserBookshelfMapper {

    @Select("SELECT b.id AS book_id, b.title AS title, b.display_title AS display_title, b.author AS author, b.cover AS cover, "
            + "b.read_count AS read_count, s.last_page AS last_page "
            + "FROM arc_user_bookshelf s JOIN arc_book b ON b.id = s.book_id WHERE s.user_id = #{userId} ORDER BY s.update_time DESC")
    List<Map<String, Object>> selectRowsByUserId(@Param("userId") long userId);

    @Insert("INSERT INTO arc_user_bookshelf (user_id, book_id, last_page) VALUES (#{userId}, #{bookId}, #{lastPage}) "
            + "ON DUPLICATE KEY UPDATE last_page = #{lastPage}, update_time = CURRENT_TIMESTAMP")
    int upsert(@Param("userId") long userId, @Param("bookId") long bookId, @Param("lastPage") int lastPage);

    @Delete("DELETE FROM arc_user_bookshelf WHERE user_id = #{userId} AND book_id = #{bookId}")
    int delete(@Param("userId") long userId, @Param("bookId") long bookId);

    @Select("SELECT COUNT(*) FROM arc_user_bookshelf WHERE user_id = #{userId} AND book_id = #{bookId}")
    int count(@Param("userId") long userId, @Param("bookId") long bookId);

    @Select("SELECT last_page FROM arc_user_bookshelf WHERE user_id = #{userId} AND book_id = #{bookId}")
    Integer selectLastPage(@Param("userId") long userId, @Param("bookId") long bookId);
}
