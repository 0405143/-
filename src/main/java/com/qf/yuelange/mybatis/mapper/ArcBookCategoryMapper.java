package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcBookCategoryEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ArcBookCategoryMapper {

    @Select("SELECT id, name, image, banner, sort, status, pid, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_book_category WHERE status = 1 ORDER BY sort, id")
    List<ArcBookCategoryEntity> selectAll();//查启用的接口

    @Select("SELECT id, name, image, banner, sort, status, pid, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_book_category ORDER BY sort, id")
    List<ArcBookCategoryEntity> selectAllForAdmin();//查所有接口

    @Select("SELECT id, name, image, banner, sort, status, pid, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_book_category WHERE id = #{id}")
    ArcBookCategoryEntity selectById(@Param("id") long id);//根据id查

    @Insert("INSERT INTO arc_book_category (name, image, banner, sort, status, pid) VALUES (#{name}, COALESCE(#{image}, ''), COALESCE(#{banner}, ''), #{sort}, #{status}, COALESCE(#{pid}, 0))")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ArcBookCategoryEntity row);//插入

    @Update("UPDATE arc_book_category SET name = #{name}, image = COALESCE(#{image}, ''), banner = COALESCE(#{banner}, ''), sort = #{sort}, "
            + "status = #{status}, pid = COALESCE(#{pid}, 0), update_time = CURRENT_TIMESTAMP WHERE id = #{id}")
    int updateById(ArcBookCategoryEntity row);//更新

    @Delete("DELETE FROM arc_book_category WHERE id = #{id}")
    int deleteById(@Param("id") long id);//删除
}
