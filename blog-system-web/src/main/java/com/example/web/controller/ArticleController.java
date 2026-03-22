package com.example.web.controller;

import com.example.common.dto.*;
import com.example.common.entity.Article;
import com.example.core.service.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ArticleController {

    private final ArticleService articleService;

    @GetMapping
    public Result<PageResult<Article>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId) {

        PageRequest pageRequest = PageRequest.builder()
                .page(page)
                .size(size)
                .keyword(keyword)
                .categoryId(categoryId)
                .build();

        PageResult<Article> result;
        if (keyword != null && !keyword.isEmpty()) {
            result = articleService.search(keyword, categoryId, pageRequest);
        } else if (categoryId != null) {
            result = articleService.findByCategory(categoryId, pageRequest);
        } else {
            result = articleService.findAll(pageRequest);
        }

        return Result.success(result);
    }

    @GetMapping("/{id}")
    public Result<Article> getById(@PathVariable Long id) {
        articleService.incrementViewCount(id);
        return articleService.findById(id)
                .map(Result::success)
                .orElse(Result.error("Article not found"));
    }

    @PostMapping
    public Result<Article> create(@RequestBody ArticleRequest request) {
        Article article = Article.builder()
                .title(request.getTitle())
                .summary(request.getSummary())
                .content(request.getContent())
                .coverImage(request.getCoverImage())
                .categoryId(request.getCategoryId())
                .status(request.getStatus() != null ? request.getStatus() : 1)
                .authorId(1L)
                .build();
        return Result.success(articleService.create(article));
    }

    @PutMapping("/{id}")
    public Result<Article> update(@PathVariable Long id, @RequestBody ArticleRequest request) {
        Article article = Article.builder()
                .title(request.getTitle())
                .summary(request.getSummary())
                .content(request.getContent())
                .coverImage(request.getCoverImage())
                .categoryId(request.getCategoryId())
                .status(request.getStatus())
                .build();
        Article updated = articleService.update(id, article);
        if (updated != null) {
            return Result.success(updated);
        }
        return Result.error("Article not found");
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        articleService.delete(id);
        return Result.success();
    }
}
