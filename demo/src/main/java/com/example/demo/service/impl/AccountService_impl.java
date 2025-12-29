package com.example.demo.service.impl;

import com.example.demo.DTOs.CreateAcccountDTO;
import com.example.demo.DTOs.UpdateAccountDTO;
import com.example.demo.model.AccountsModel;
import com.example.demo.model.UserModel;
import com.example.demo.repository.AccountsRepo;
import com.example.demo.repository.UserRepo;
import com.example.demo.service.AccountsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.UUID;

@Service
public class AccountService_impl implements AccountsService {

    @Autowired
    AccountsRepo accountsRepo;
    @Autowired
    UserRepo userRepo;
    @Override
    public AccountsModel createAccount(CreateAcccountDTO accountDTO) {
        AccountsModel accountsModel = new AccountsModel();
        accountsModel.setName(accountDTO.getName());
        accountsModel.setCreated_by(accountDTO.getCreated_by());
        accountsModel.setBalance(accountDTO.getBalance());
        accountsModel.setActive(accountDTO.getActive());
        accountsModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        accountsModel.setUpdated_at(new Timestamp(System.currentTimeMillis()));
        UserModel userModel = userRepo.findById(UUID.fromString(accountDTO.getUser_id())).orElseThrow(() -> new RuntimeException());
        accountsModel.setUserModel(userModel);
        accountsRepo.save(accountsModel);
        return accountsModel;
    }

    @Override
    public AccountsModel getAccount(UUID id) {
        AccountsModel accountsModel = accountsRepo.findById(id).orElseThrow(() -> new RuntimeException());
        return accountsModel;
    }

    @Override
    public AccountsModel updateAccount(UpdateAccountDTO accountDTO) {
        AccountsModel accountsModel = accountsRepo.findById(UUID.fromString(accountDTO.getId())).orElseThrow(() -> new RuntimeException());
        accountsModel.setName(accountDTO.getName());
        accountsModel.setBalance(accountDTO.getBalance());
        accountsModel.setActive(accountDTO.getActive());
        accountsModel.setUpdated_at(new Timestamp(System.currentTimeMillis()));
        accountsRepo.save(accountsModel);
        return accountsModel;
    }
}
