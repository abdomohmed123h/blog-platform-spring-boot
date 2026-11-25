package com.example.blog.mapper;

import com.example.blog.domin.PostStatus;
import com.example.blog.domin.dtos.CatrgoryDto;
import com.example.blog.domin.dtos.CreatCategoryRequest;
import com.example.blog.domin.entity.Category;
import com.example.blog.domin.entity.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface CategroyMapper {
    Category toEntity(CreatCategoryRequest creatCategoryRequest);

    @Mapping(target = "postCount", source = "posts", qualifiedByName = "calculatePostCount")
    CatrgoryDto toDto(Category category);

    @Named("calculatePostCount")
    default long calculatePostCount(List<Post> posts) {
        if (posts == null) {
            return 0;
        }
        return posts.stream()
                .filter(post -> PostStatus.PUBLISHD.equals(post.getPostStatus()))
                .count();
    }
}