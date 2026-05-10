package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcReadingBannerEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ArcReadingBannerMapper {

    @Select("SELECT id, image, book_id AS bookId, sort, status FROM arc_reading_banner WHERE status = 1 ORDER BY sort, id")
    List<ArcReadingBannerEntity> selectAll();

    @Select("SELECT id, image, book_id AS bookId, sort, status FROM arc_reading_banner ORDER BY sort, id")
    List<ArcReadingBannerEntity> selectAllForAdmin();

    @Insert("INSERT INTO arc_reading_banner (image, book_id, sort, status) VALUES (#{image}, #{bookId}, #{sort}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ArcReadingBannerEntity row);

    @Update("UPDATE arc_reading_banner SET image = #{image}, book_id = #{bookId}, sort = #{sort}, status = #{status} WHERE id = #{id}")
    int updateById(ArcReadingBannerEntity row);

    @Delete("DELETE FROM arc_reading_banner WHERE id = #{id}")
    int deleteById(@Param("id") long id);
}
