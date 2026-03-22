package com.example.core.service;

import com.example.common.entity.Comment;
import com.example.common.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    public List<Comment> findByArticleId(Long articleId) {
        return commentRepository.findByArticleIdAndStatusOrderByCreateTimeDesc(articleId, 1);
    }

    public Optional<Comment> findById(Long id) {
        return commentRepository.findById(id);
    }

    @Transactional
    public Comment create(Comment comment) {
        return commentRepository.save(comment);
    }

    @Transactional
    public void delete(Long id) {
        commentRepository.deleteById(id);
    }

    @Transactional
    public void updateStatus(Long id, Integer status) {
        commentRepository.findById(id).ifPresent(comment -> {
            comment.setStatus(status);
            commentRepository.save(comment);
        });
    }
}
