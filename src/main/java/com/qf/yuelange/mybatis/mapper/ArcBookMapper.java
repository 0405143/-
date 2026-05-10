package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcBookEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ArcBookMapper {

    @Select("SELECT id, category_id AS categoryId, title, display_title AS displayTitle, intro, display_intro AS displayIntro, "
            + "cover, price, read_count AS readCount, author, total_pages AS totalPages, max_readable_page AS maxReadablePage, "
            + "can_read_full AS canReadFull, status, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_book WHERE id = #{id} AND status = 1")
    ArcBookEntity selectById(@Param("id") long id);

    @Select("SELECT id, category_id AS categoryId, title, display_title AS displayTitle, intro, display_intro AS displayIntro, "
            + "cover, price, read_count AS readCount, author, total_pages AS totalPages, max_readable_page AS maxReadablePage, "
            + "can_read_full AS canReadFull, status, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_book WHERE id = #{id}")
    ArcBookEntity selectByIdAny(@Param("id") long id);

    @Select("SELECT COUNT(*) FROM arc_book")
    long countAll();

    @Select("SELECT id, category_id AS categoryId, title, display_title AS displayTitle, intro, display_intro AS displayIntro, "
            + "cover, price, read_count AS readCount, author, total_pages AS totalPages, max_readable_page AS maxReadablePage, "
            + "can_read_full AS canReadFull, status, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_book ORDER BY id DESC LIMIT #{limit} OFFSET #{offset}")
    List<ArcBookEntity> selectAdminPage(@Param("offset") int offset, @Param("limit") int limit);

    @Update("UPDATE arc_book SET category_id = #{categoryId}, title = #{title}, display_title = #{displayTitle}, "
            + "intro = #{intro}, display_intro = #{displayIntro}, cover = #{cover}, price = #{price}, read_count = #{readCount}, "
            + "author = #{author}, total_pages = #{totalPages}, max_readable_page = #{maxReadablePage}, "
            + "can_read_full = #{canReadFull}, status = #{status}, update_time = CURRENT_TIMESTAMP WHERE id = #{id}")
    int updateById(ArcBookEntity row);

    @Insert("INSERT INTO arc_book (category_id, title, display_title, intro, display_intro, cover, price, read_count, "
            + "author, total_pages, max_readable_page, can_read_full, status) VALUES (#{categoryId}, #{title}, "
            + "#{displayTitle}, #{intro}, #{displayIntro}, #{cover}, #{price}, #{readCount}, #{author}, #{totalPages}, "
            + "#{maxReadablePage}, #{canReadFull}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(ArcBookEntity row);

    @Delete("DELETE FROM arc_book WHERE id = #{id}")
    int deleteById(@Param("id") long id);

    @Select("<script>" +
            "SELECT id, category_id AS categoryId, title, display_title AS displayTitle, intro, display_intro AS displayIntro, " +
            "cover, price, read_count AS readCount, author, total_pages AS totalPages, max_readable_page AS maxReadablePage, " +
            "can_read_full AS canReadFull, status, create_time AS createTime, update_time AS updateTime " +
            "FROM arc_book WHERE status = 1 " +
            "<if test='categoryId != null and categoryId > 0'> " +
            "AND category_id IN (" +
            "    WITH RECURSIVE category_tree AS (" +
            "        SELECT id FROM arc_book_category WHERE id = #{categoryId} " +
            "        UNION ALL " +
            "        SELECT c.id FROM arc_book_category c JOIN category_tree ct ON c.pid = ct.id " +
            "    ) " +
            "    SELECT id FROM category_tree " +
            ") " +
            "</if>" +
            "ORDER BY id DESC LIMIT #{limit} OFFSET #{offset}" +
            "</script>")
    List<ArcBookEntity> selectPage(@Param("categoryId") Long categoryId, @Param("offset") int offset, @Param("limit") int limit);

    @Select("<script>" +
            "SELECT COUNT(*) FROM arc_book WHERE status = 1 " +
            "<if test='categoryId != null and categoryId > 0'> " +
            "AND category_id IN (" +
            "    WITH RECURSIVE category_tree AS (" +
            "        SELECT id FROM arc_book_category WHERE id = #{categoryId} " +
            "        UNION ALL " +
            "        SELECT c.id FROM arc_book_category c JOIN category_tree ct ON c.pid = ct.id " +
            "    ) " +
            "    SELECT id FROM category_tree " +
            ") " +
            "</if>" +
            "</script>")
    int countByCategory(@Param("categoryId") Long categoryId);

    @Select("SELECT id, category_id AS categoryId, title, display_title AS displayTitle, intro, display_intro AS displayIntro, "
            + "cover, price, read_count AS readCount, author, total_pages AS totalPages, max_readable_page AS maxReadablePage, "
            + "can_read_full AS canReadFull, status, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_book WHERE status = 1 AND (LOWER(title) LIKE #{kw} OR LOWER(display_title) LIKE #{kw} "
            + "OR LOWER(intro) LIKE #{kw} OR LOWER(author) LIKE #{kw}) ORDER BY id")
    List<ArcBookEntity> search(@Param("kw") String keywordLike);
}
