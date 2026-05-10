package com.qf.yuelange.mybatis.mapper;

import com.qf.yuelange.mybatis.entity.ArcCmsPageEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ArcCmsPageMapper {

    @Select("SELECT page_key AS pageKey, title, content_html AS contentHtml, update_time AS updateTime "
            + "FROM arc_cms_page WHERE page_key = #{key}")
    ArcCmsPageEntity selectByKey(@Param("key") String key);
}
