package com.personal.website.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.personal.website.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
    
    @Select("<script>" +
            "SELECT a.*, c.name as category_name, u.nickname as author_name " +
            "FROM article a " +
            "LEFT JOIN category c ON a.category_id = c.id " +
            "LEFT JOIN user u ON a.user_id = u.id " +
            "WHERE 1=1 " +
            "<if test='status != null'>AND a.status = #{status}</if> " +
            "<if test='categoryId != null'>AND a.category_id = #{categoryId}</if> " +
            "<if test='keyword != null and keyword != \"\"'>AND (a.title LIKE CONCAT('%',#{keyword},'%') OR a.summary LIKE CONCAT('%',#{keyword},'%'))</if> " +
            "ORDER BY a.published_at DESC" +
            "</script>")
    IPage<Article> selectArticlePage(Page<Article> page, 
                                     @Param("status") Integer status,
                                     @Param("categoryId") Long categoryId,
                                     @Param("keyword") String keyword);
    
    @Select("SELECT a.*, c.name as category_name, u.nickname as author_name " +
            "FROM article a " +
            "LEFT JOIN category c ON a.category_id = c.id " +
            "LEFT JOIN user u ON a.user_id = u.id " +
            "WHERE a.id = #{id}")
    Article selectArticleDetail(@Param("id") Long id);
}
