package com.example.core.service;

import com.example.common.dto.PageRequest;
import com.example.common.dto.PageResult;
import com.example.common.entity.Article;
import com.example.common.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;

    public PageResult<Article> findAll(PageRequest pageRequest) {
        Pageable pageable = PageRequest.of(
                pageRequest.getPage() - 1,
                pageRequest.getSize(),
                Sort.by(Sort.Direction.DESC, "createTime")
        );

        Page<Article> page = articleRepository.findByStatus(1, pageable);
        return buildPageResult(page);
    }

    public PageResult<Article> findByCategory(Long categoryId, PageRequest pageRequest) {
        Pageable pageable = PageRequest.of(
                pageRequest.getPage() - 1,
                pageRequest.getSize(),
                Sort.by(Sort.Direction.DESC, "createTime")
        );

        Page<Article> page = articleRepository.findByCategoryId(categoryId, pageable);
        return buildPageResult(page);
    }

    public PageResult<Article> search(String keyword, Long categoryId, PageRequest pageRequest) {
        Pageable pageable = PageRequest.of(
                pageRequest.getPage() - 1,
                pageRequest.getSize(),
                Sort.by(Sort.Direction.DESC, "createTime")
        );

        Page<Article> page;
        if (categoryId != null) {
            page = articleRepository.searchByCategoryAndKeyword(1, categoryId, keyword, pageable);
        } else {
            page = articleRepository.searchByKeyword(1, keyword, pageable);
        }
        return buildPageResult(page);
    }

    public Optional<Article> findById(Long id) {
        return articleRepository.findById(id);
    }

    @Transactional
    public Article create(Article article) {
        return articleRepository.save(article);
    }

    @Transactional
    public Article update(Long id, Article article) {
        Optional<Article> existing = articleRepository.findById(id);
        if (existing.isPresent()) {
            Article a = existing.get();
            if (article.getTitle() != null) a.setTitle(article.getTitle());
            if (article.getSummary() != null) a.setSummary(article.getSummary());
            if (article.getContent() != null) a.setContent(article.getContent());
            if (article.getCoverImage() != null) a.setCoverImage(article.getCoverImage());
            if (article.getCategoryId() != null) a.setCategoryId(article.getCategoryId());
            if (article.getStatus() != null) a.setStatus(article.getStatus());
            return articleRepository.save(a);
        }
        return null;
    }

    @Transactional
    public void delete(Long id) {
        articleRepository.deleteById(id);
    }

    @Transactional
    public void incrementViewCount(Long id) {
        articleRepository.findById(id).ifPresent(article -> {
            article.setViewCount(article.getViewCount() + 1);
            articleRepository.save(article);
        });
    }

    private PageResult<Article> buildPageResult(Page<Article> page) {
        return PageResult.<Article>builder()
                .records(page.getContent())
                .total(page.getTotalElements())
                .page(page.getNumber() + 1)
                .size(page.getSize())
                .totalPages(page.getTotalPages())
                .build();
    }
}
