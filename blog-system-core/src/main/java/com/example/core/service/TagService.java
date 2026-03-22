package com.example.core.service;

import com.example.common.entity.Tag;
import com.example.common.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TagService {

    private final TagRepository tagRepository;

    public List<Tag> findAll() {
        return tagRepository.findAll();
    }

    public Optional<Tag> findById(Long id) {
        return tagRepository.findById(id);
    }

    public Optional<Tag> findBySlug(String slug) {
        return tagRepository.findBySlug(slug);
    }

    @Transactional
    public Tag create(Tag tag) {
        return tagRepository.save(tag);
    }

    @Transactional
    public Tag update(Long id, Tag tag) {
        Optional<Tag> existing = tagRepository.findById(id);
        if (existing.isPresent()) {
            Tag t = existing.get();
            if (tag.getName() != null) t.setName(tag.getName());
            if (tag.getSlug() != null) t.setSlug(tag.getSlug());
            return tagRepository.save(t);
        }
        return null;
    }

    @Transactional
    public void delete(Long id) {
        tagRepository.deleteById(id);
    }
}
