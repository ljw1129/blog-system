package com.example.web.controller;

import com.example.common.dto.CommentRequest;
import com.example.common.dto.Result;
import com.example.common.entity.Comment;
import com.example.core.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles/{articleId}/comments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CommentController {

    private final CommentService commentService;

    @GetMapping
    public Result<List<Comment>> list(@PathVariable Long articleId) {
        return Result.success(commentService.findByArticleId(articleId));
    }

    @PostMapping
    public Result<Comment> create(@PathVariable Long articleId, @RequestBody CommentRequest request) {
        Comment comment = Comment.builder()
                .articleId(articleId)
                .content(request.getContent())
                .parentId(request.getParentId())
                .userId(1L)
                .status(1)
                .build();
        return Result.success(commentService.create(comment));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        commentService.delete(id);
        return Result.success();
    }
}
