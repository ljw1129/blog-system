package com.example.common.dto;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class PageRequest {
    private Integer page = 1;
    private Integer size = 10;
    private String keyword;
    private Long categoryId;
    private Long tagId;
}
