package com.example.demo.controller;


import com.example.demo.DTOs.CreateCategoryDTO;
import com.example.demo.DTOs.SuccessMsgDTO;
import com.example.demo.model.CategoriesModel;
import com.example.demo.service.CategoriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/categories")
public class CategoriesController {

    @Autowired
    CategoriesService categoriesService;
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody CreateCategoryDTO categoryDTO){
        CategoriesModel categoriesModel = categoriesService.createCategory(categoryDTO);
        return ResponseEntity.ok(categoriesModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategory(@PathVariable String id){
        CategoriesModel categoriesModel = categoriesService.getCategory(UUID.fromString(id));
        return ResponseEntity.ok(categoriesModel);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable String id){
        SuccessMsgDTO successMsgDTO = categoriesService.deleteCategory(UUID.fromString(id));
        return ResponseEntity.ok(successMsgDTO);
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getCategories(){
        List<CategoriesModel> categoriesModels = categoriesService.getCategories();
        return ResponseEntity.ok(categoriesModels);
    }
}
