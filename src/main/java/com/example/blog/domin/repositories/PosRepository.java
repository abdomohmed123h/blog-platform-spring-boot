package com.example.blog.domin.repositories;

import com.example.blog.domin.PostStatus;
import com.example.blog.domin.entity.Category;
import com.example.blog.domin.entity.Post;
import com.example.blog.domin.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PosRepository extends JpaRepository<Post, UUID> {
    List<Post> findAllByPostStatusAndCategoryAndTagsContaining(
            PostStatus postStatus, Category category, Tag tag);

    List<Post> findAllByPostStatusAndCategory(PostStatus postStatus, Category category);

    List<Post> findAllByPostStatusAndTagsContaining(PostStatus postStatus, Tag tag);

    List<Post> findAllByPostStatus(PostStatus postStatus);
}
