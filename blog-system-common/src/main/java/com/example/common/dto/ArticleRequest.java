package com.example.common.dto;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class ArticleRequest {
    private Long id;
    private String title;
    private String summary;
    private String content;
    private String coverImage;
    private Long categoryId;
    private Integer status;
}
