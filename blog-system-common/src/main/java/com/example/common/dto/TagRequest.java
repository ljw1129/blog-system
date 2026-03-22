package com.example.common.dto;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class TagRequest {
    private Long id;
    private String name;
    private String slug;
}
