package com.personal.website.controller;

import com.personal.website.common.PageResult;
import com.personal.website.common.Result;
import com.personal.website.dto.ArticleRequest;
import com.personal.website.entity.Article;
import com.personal.website.security.CurrentUser;
import com.personal.website.service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {
    
    private final ArticleService articleService;
    
    @GetMapping
    public Result<PageResult<Article>> getArticles(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {
        return Result.success(articleService.getArticles(page, size, status, categoryId, keyword));
    }
    
    @GetMapping("/{id}")
    public Result<Article> getArticle(@PathVariable Long id) {
        Article article = articleService.getArticleById(id);
        if (article == null) {
            return Result.error(404, "文章不存在");
        }
        return Result.success(article);
    }
    
    @PostMapping
    public Result<Article> createArticle(@Valid @RequestBody ArticleRequest request, @CurrentUser Long userId) {
        return Result.success(articleService.createArticle(request, userId));
    }
    
    @PutMapping("/{id}")
    public Result<Article> updateArticle(@PathVariable Long id, @Valid @RequestBody ArticleRequest request) {
        return Result.success(articleService.updateArticle(id, request));
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteArticle(@PathVariable Long id) {
        articleService.deleteArticle(id);
        return Result.success();
    }
}
