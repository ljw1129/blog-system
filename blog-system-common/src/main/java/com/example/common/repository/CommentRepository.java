package com.example.common.repository;

import com.example.common.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByArticleIdAndStatusOrderByCreateTimeDesc(Long articleId, Integer status);

    List<Comment> findByParentId(Long parentId);
}
