package com.example.blog.domin.servies.impl;

import com.example.blog.domin.PostStatus;
import com.example.blog.domin.entity.Category;
import com.example.blog.domin.entity.Post;
import com.example.blog.domin.entity.Tag;
import com.example.blog.domin.repositories.PosRepository;
import com.example.blog.domin.servies.CategoryService;
import com.example.blog.domin.servies.PostService;
import com.example.blog.domin.servies.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PosRepository postRepository;
    private final CategoryService categoryService;
    private final TagService tagService;

    @Override
    @Transactional(readOnly = true)
    public List<Post> getAllPosts(UUID categoryId, UUID tagId) {
        PostStatus publishedStatus = PostStatus.PUBLISHD;

        if (categoryId != null && tagId != null) {
            Category category = categoryService.getCategoryById(categoryId);
            Tag tag = tagService.getTagById(tagId);
            return postRepository.findAllByPostStatusAndCategoryAndTagsContaining(
                    publishedStatus, category, tag);
        }
        if (categoryId != null) {
            Category category = categoryService.getCategoryById(categoryId);
            return postRepository.findAllByPostStatusAndCategory(publishedStatus, category);
        }
        if (tagId != null) {
            Tag tag = tagService.getTagById(tagId);
            return postRepository.findAllByPostStatusAndTagsContaining(publishedStatus, tag);
        }
        return postRepository.findAllByPostStatus(publishedStatus);
    }
}
