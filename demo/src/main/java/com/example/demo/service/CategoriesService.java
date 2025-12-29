package com.example.demo.service;

import com.example.demo.DTOs.CreateCategoryDTO;
import com.example.demo.DTOs.SuccessMsgDTO;
import com.example.demo.model.CategoriesModel;

import java.util.List;
import java.util.UUID;

public interface CategoriesService {
    public CategoriesModel createCategory(CreateCategoryDTO categoryDTO);
    public CategoriesModel getCategory(UUID id);
    public SuccessMsgDTO deleteCategory(UUID id);
    public List<CategoriesModel> getCategories();
}
