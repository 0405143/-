package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcBookPageEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArcBookPageMapper {

    @Select("SELECT id, book_id AS bookId, page_no AS pageNo, image, audio FROM arc_book_page WHERE book_id = #{bookId} ORDER BY page_no")
    List<ArcBookPageEntity> selectByBookId(@Param("bookId") long bookId);
}
