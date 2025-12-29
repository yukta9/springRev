package com.example.demo.repository;

import com.example.demo.model.CategoriesModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoriesRepo extends JpaRepository<CategoriesModel, UUID> {
}
