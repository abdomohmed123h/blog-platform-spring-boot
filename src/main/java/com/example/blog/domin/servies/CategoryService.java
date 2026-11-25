package com.example.blog.domin.servies;

import com.example.blog.domin.entity.Category;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    List<Category> listCategries();
    Category creatCategory(Category category);
    void  deletecatcorybyid(UUID id);
    Category getCategoryById(UUID id);
}
