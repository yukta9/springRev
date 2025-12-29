package com.example.demo.service.impl;

import com.example.demo.DTOs.CreateCategoryDTO;
import com.example.demo.DTOs.SuccessMsgDTO;
import com.example.demo.model.CategoriesModel;
import com.example.demo.model.UserModel;
import com.example.demo.repository.CategoriesRepo;
import com.example.demo.repository.UserRepo;
import com.example.demo.service.CategoriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;


@Service
public class CategoriesService_impl implements CategoriesService {
    @Autowired
    CategoriesRepo categoriesRepo;
    @Autowired
    UserRepo userRepo;
    @Override
    public CategoriesModel createCategory(CreateCategoryDTO categoryDTO) {
        CategoriesModel categoriesModel = new CategoriesModel();
        categoriesModel.setName(categoryDTO.getName());
        categoriesModel.setType(categoryDTO.getType());
        categoriesModel.setCreated_by(categoryDTO.getCreated_by());
        categoriesModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        categoriesModel.setUpdated_at(new Timestamp(System.currentTimeMillis()));
        UserModel userModel = userRepo.findById(UUID.fromString(categoryDTO.getUser_id())).orElseThrow(() -> new RuntimeException());
        categoriesModel.setUserModel(userModel);
        categoriesRepo.save(categoriesModel);
        return categoriesModel;
    }

    @Override
    public CategoriesModel getCategory(UUID id) {
        CategoriesModel categoriesModel = categoriesRepo.findById(id).orElseThrow(() -> new RuntimeException());
        return categoriesModel;
    }

    @Override
    public SuccessMsgDTO deleteCategory(UUID id) {
        categoriesRepo.deleteById(id);
        return new SuccessMsgDTO("Deleted successfully");
    }

    @Override
    public List<CategoriesModel> getCategories() {
        List<CategoriesModel> categoriesModels = categoriesRepo.findAll();
        return categoriesModels;
    }
}
