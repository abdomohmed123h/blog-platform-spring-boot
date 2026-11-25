package com.example.blog.controllers;

import com.example.blog.domin.dtos.CatrgoryDto;
import com.example.blog.domin.dtos.CreatCategoryRequest;
import com.example.blog.domin.entity.Category;
import com.example.blog.domin.servies.CategoryService;
import com.example.blog.mapper.CategroyMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final CategroyMapper categroyMapper;

    @GetMapping
    public ResponseEntity<List<CatrgoryDto>> listCategories() {
        List<CatrgoryDto> categories = categoryService.listCategries().stream()
                .map(category -> categroyMapper.toDto(category))
                .toList();
        return ResponseEntity.ok(categories);
    }

    @PostMapping
    public ResponseEntity<CatrgoryDto> creatCategory(@Valid @RequestBody CreatCategoryRequest creatCategoryRequest) {
        Category categorytoCreate = categroyMapper.toEntity(creatCategoryRequest);
        Category saveCategory = categoryService.creatCategory(categorytoCreate);
        return new ResponseEntity<>(
                categroyMapper.toDto(saveCategory),
                HttpStatus.CREATED
        );
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deletCtocory(@PathVariable UUID id) {
        categoryService.deletecatcorybyid(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}