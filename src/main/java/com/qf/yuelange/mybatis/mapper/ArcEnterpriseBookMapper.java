package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcBookEntity;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Delete;

import java.util.List;

@Mapper
public interface ArcEnterpriseBookMapper {

    @Insert("<script>" +
            "INSERT IGNORE INTO arc_enterprise_book (enterprise_id, book_id, create_time) VALUES " +
            "<foreach collection='bookIds' item='bookId' separator=','>" +
            "(#{enterpriseId}, #{bookId}, NOW())" +
            "</foreach>" +
            "</script>")
    void batchInsert(@Param("enterpriseId") Long enterpriseId, @Param("bookIds") List<Long> bookIds);

    @Delete("DELETE FROM arc_enterprise_book WHERE enterprise_id = #{enterpriseId}")
    int deleteByEnterpriseId(@Param("enterpriseId") Long enterpriseId);

    @Select("SELECT b.* FROM arc_book b " +
            "INNER JOIN arc_enterprise_book eb ON b.id = eb.book_id " +
            "WHERE eb.enterprise_id = #{enterpriseId} " +
            "ORDER BY b.id DESC")
    List<ArcBookEntity> selectBooksByEnterpriseId(@Param("enterpriseId") Long enterpriseId);

    @Select("SELECT EXISTS(SELECT 1 FROM arc_enterprise_book WHERE enterprise_id = #{enterpriseId} AND book_id = #{bookId})")
    boolean existsByEnterpriseIdAndBookId(@Param("enterpriseId") Long enterpriseId, @Param("bookId") Long bookId);
}
