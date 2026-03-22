package com.example.common.repository;

import com.example.common.entity.ArticleTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleTagRepository extends JpaRepository<ArticleTag, Long> {

    List<ArticleTag> findByArticleId(Long articleId);

    void deleteByArticleId(Long articleId);
}
