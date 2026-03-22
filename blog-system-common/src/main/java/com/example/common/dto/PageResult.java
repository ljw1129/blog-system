package com.example.common.dto;

import lombok.Data;
import lombok.Builder;
import java.util.List;

@Data
@Builder
public class PageResult<T> {
    private List<T> records;
    private Long total;
    private Integer page;
    private Integer size;
    private Integer totalPages;
}
