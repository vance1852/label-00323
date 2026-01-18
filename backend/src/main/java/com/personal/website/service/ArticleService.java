package com.personal.website.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.personal.website.common.PageResult;
import com.personal.website.dto.ArticleRequest;
import com.personal.website.entity.Article;
import com.personal.website.mapper.ArticleMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class ArticleService {
    
    private final ArticleMapper articleMapper;
    
    public PageResult<Article> getArticles(int page, int size, Integer status, Long categoryId, String keyword) {
        Page<Article> pageParam = new Page<>(page, size);
        return PageResult.of(articleMapper.selectArticlePage(pageParam, status, categoryId, keyword));
    }
    
    public Article getArticleById(Long id) {
        Article article = articleMapper.selectArticleDetail(id);
        if (article != null) {
            articleMapper.updateById(article);
            article.setViewCount(article.getViewCount() + 1);
        }
        return article;
    }
    
    @Transactional
    public Article createArticle(ArticleRequest request, Long userId) {
        Article article = new Article();
        article.setTitle(request.getTitle());
        article.setSummary(request.getSummary());
        article.setContent(request.getContent());
        article.setCoverImage(request.getCoverImage());
        article.setCategoryId(request.getCategoryId());
        article.setUserId(userId);
        article.setStatus(request.getStatus());
        article.setViewCount(0);
        article.setCreatedAt(LocalDateTime.now());
        article.setUpdatedAt(LocalDateTime.now());
        if (request.getStatus() == 1) {
            article.setPublishedAt(LocalDateTime.now());
        }
        articleMapper.insert(article);
        log.info("Created article: id={}, title={}", article.getId(), article.getTitle());
        return article;
    }
    
    @Transactional
    public Article updateArticle(Long id, ArticleRequest request) {
        Article article = articleMapper.selectById(id);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        article.setTitle(request.getTitle());
        article.setSummary(request.getSummary());
        article.setContent(request.getContent());
        article.setCoverImage(request.getCoverImage());
        article.setCategoryId(request.getCategoryId());
        article.setStatus(request.getStatus());
        article.setUpdatedAt(LocalDateTime.now());
        if (request.getStatus() == 1 && article.getPublishedAt() == null) {
            article.setPublishedAt(LocalDateTime.now());
        }
        articleMapper.updateById(article);
        log.info("Updated article: id={}", id);
        return article;
    }
    
    @Transactional
    public void deleteArticle(Long id) {
        articleMapper.deleteById(id);
        log.info("Deleted article: id={}", id);
    }
}
