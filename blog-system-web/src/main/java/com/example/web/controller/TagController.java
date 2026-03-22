package com.example.web.controller;

import com.example.common.dto.Result;
import com.example.common.dto.TagRequest;
import com.example.common.entity.Tag;
import com.example.core.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TagController {

    private final TagService tagService;

    @GetMapping
    public Result<List<Tag>> list() {
        return Result.success(tagService.findAll());
    }

    @GetMapping("/{id}")
    public Result<Tag> getById(@PathVariable Long id) {
        return tagService.findById(id)
                .map(Result::success)
                .orElse(Result.error("Tag not found"));
    }

    @PostMapping
    public Result<Tag> create(@RequestBody TagRequest request) {
        Tag tag = Tag.builder()
                .name(request.getName())
                .slug(request.getSlug())
                .build();
        return Result.success(tagService.create(tag));
    }

    @PutMapping("/{id}")
    public Result<Tag> update(@PathVariable Long id, @RequestBody TagRequest request) {
        Tag tag = Tag.builder()
                .name(request.getName())
                .slug(request.getSlug())
                .build();
        Tag updated = tagService.update(id, tag);
        if (updated != null) {
            return Result.success(updated);
        }
        return Result.error("Tag not found");
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        tagService.delete(id);
        return Result.success();
    }
}
