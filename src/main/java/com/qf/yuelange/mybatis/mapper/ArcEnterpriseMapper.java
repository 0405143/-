package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcEnterpriseEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ArcEnterpriseMapper {

    @Select("SELECT id, name, description, status, create_time AS createTime FROM arc_enterprise WHERE status = 1 ORDER BY id")
    List<ArcEnterpriseEntity> selectAll();

    @Select("SELECT id, name, description, status, create_time AS createTime FROM arc_enterprise ORDER BY id")
    List<ArcEnterpriseEntity> selectAllForAdmin();

    @Select("SELECT id, name, description, status, create_time AS createTime FROM arc_enterprise WHERE id = #{id} LIMIT 1")
    ArcEnterpriseEntity selectById(@Param("id") long id);

    @Insert("INSERT INTO arc_enterprise (name, description, status) VALUES (#{name}, #{description}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ArcEnterpriseEntity row);

    @Update("UPDATE arc_enterprise SET name = #{name}, description = #{description}, status = #{status} WHERE id = #{id}")
    int updateById(ArcEnterpriseEntity row);

    @Delete("DELETE FROM arc_enterprise WHERE id = #{id}")
    int deleteById(@Param("id") long id);
}
