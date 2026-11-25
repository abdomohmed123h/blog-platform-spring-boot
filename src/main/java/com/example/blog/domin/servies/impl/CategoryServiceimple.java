package com.example.blog.domin.servies.impl;

import com.example.blog.domin.entity.Category;
import com.example.blog.domin.repositories.CategoryRepository;
import com.example.blog.domin.servies.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceimple implements CategoryService {

    private final CategoryRepository categoryRepository;


    @Override
    public List<Category> listCategries() {

        return categoryRepository.findAllWithPostCont();
    }

    @Override
    @Transactional
    public Category creatCategory(Category category) {
        String categorName=category.getName();
        if (categoryRepository.existsByNameIgnoreCase(categorName)){
            throw new IllegalArgumentException("Category already exists with name:"+ categorName);
        }
        return categoryRepository.save(category);
    }

    @Override
    public void deletecatcorybyid(UUID id) {
        Optional<Category> category =categoryRepository.findById(id);
        if (category.isPresent()){
            if (category.get().getPosts().size()>0){
                throw new IllegalArgumentException("catecoryhas posre whth relatin");
            }
            categoryRepository.deleteById(id);
        }

    }

    @Override
    @Transactional(readOnly = true)
    public Category getCategoryById(UUID id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found with id " + id));
    }
}
