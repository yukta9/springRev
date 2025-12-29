package com.example.demo.repository;

import com.example.demo.model.AccountsModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AccountsRepo extends JpaRepository<AccountsModel, UUID> {
}
