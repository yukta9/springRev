package com.example.demo.service;

import com.example.demo.DTOs.CreateAcccountDTO;
import com.example.demo.DTOs.UpdateAccountDTO;
import com.example.demo.model.AccountsModel;

import java.util.UUID;

public interface AccountsService {
    public AccountsModel createAccount(CreateAcccountDTO accountDTO);
    public AccountsModel getAccount(UUID id);
    public AccountsModel updateAccount(UpdateAccountDTO accountDTO);
}
