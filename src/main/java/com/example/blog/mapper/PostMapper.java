package com.example.blog.mapper;

import com.example.blog.domin.dtos.PostDto;
import com.example.blog.domin.entity.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        uses = {CategroyMapper.class, TagMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface PostMapper {
    @Mapping(target = "author", source = "author")
    @Mapping(target = "category", source = "category")
    @Mapping(target = "tags", source = "tags")
    @Mapping(target = "createdAt", source = "creetedAt")
    @Mapping(target = "status", source = "postStatus")
    PostDto toDto(Post post);
}
