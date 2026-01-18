package com.personal.website.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.personal.website.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {
    
    @Select("SELECT c.*, COUNT(a.id) as article_count " +
            "FROM category c " +
            "LEFT JOIN article a ON c.id = a.category_id AND a.status = 1 " +
            "GROUP BY c.id " +
            "ORDER BY c.sort_order ASC")
    List<Category> selectCategoriesWithCount();
}
