package com.example.blog.domin.servies;

import com.example.blog.domin.entity.Tag;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface TagService {
    List<Tag> getTags();

    List<Tag> createTags(Set<String> names);

    void deleteTag(UUID id);

    Tag getTagById(UUID id);
}