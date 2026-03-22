package com.example.common.dto;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class CategoryRequest {
    private Long id;
    private String name;
    private String slug;
    private String description;
    private Integer sort;
}
