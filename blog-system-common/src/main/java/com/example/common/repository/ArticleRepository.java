package com.example.common.repository;

import com.example.common.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

    Page<Article> findByStatus(Integer status, Pageable pageable);

    Page<Article> findByCategoryId(Long categoryId, Pageable pageable);

    @Query("SELECT a FROM Article a WHERE a.status = :status AND (a.title LIKE %:keyword% OR a.summary LIKE %:keyword%)")
    Page<Article> searchByKeyword(@Param("status") Integer status, @Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT a FROM Article a WHERE a.status = :status AND a.categoryId = :categoryId AND (a.title LIKE %:keyword% OR a.summary LIKE %:keyword%)")
    Page<Article> searchByCategoryAndKeyword(@Param("status") Integer status, @Param("categoryId") Long categoryId, @Param("keyword") String keyword, Pageable pageable);
}
