package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcVipPackageEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ArcVipPackageMapper {

    @Select("SELECT id, name, price, days, months, sort, status, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_vip_package WHERE id = #{id} AND status = 1")
    ArcVipPackageEntity selectById(@Param("id") int id);

    @Select("SELECT id, name, price, days, months, sort, status, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_vip_package WHERE status = 1 ORDER BY sort, id")
    List<ArcVipPackageEntity> selectAll();

    @Select("SELECT id, name, price, days, months, sort, status, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_vip_package ORDER BY sort, id")
    List<ArcVipPackageEntity> selectAllForAdmin();

    @Select("SELECT id, name, price, days, months, sort, status, create_time AS createTime, update_time AS updateTime "
            + "FROM arc_vip_package WHERE id = #{id}")
    ArcVipPackageEntity selectByIdForAdmin(@Param("id") int id);

    @Insert("INSERT INTO arc_vip_package (name, price, days, months, sort, status) VALUES (#{name}, #{price}, #{days}, #{months}, #{sort}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ArcVipPackageEntity row);

    @Update("UPDATE arc_vip_package SET name = #{name}, price = #{price}, days = #{days}, months = #{months}, "
            + "sort = #{sort}, status = #{status}, update_time = CURRENT_TIMESTAMP WHERE id = #{id}")
    int updateById(ArcVipPackageEntity row);

    @Delete("DELETE FROM arc_vip_package WHERE id = #{id}")
    int deleteById(@Param("id") int id);
}
