package com.example.common.dto;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class CommentRequest {
    private Long articleId;
    private String content;
    private Long parentId;
}
