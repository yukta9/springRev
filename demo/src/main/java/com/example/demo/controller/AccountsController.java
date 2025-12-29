package com.example.demo.controller;


import com.example.demo.DTOs.CreateAcccountDTO;
import com.example.demo.DTOs.UpdateAccountDTO;
import com.example.demo.model.AccountsModel;
import com.example.demo.service.AccountsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/account")
public class AccountsController {

    @Autowired
    AccountsService accountsService;
    @PostMapping
    public ResponseEntity<?> createAccount(@RequestBody CreateAcccountDTO acccountDTO){
        AccountsModel accountsModel = accountsService.createAccount(acccountDTO);
        return ResponseEntity.ok(accountsModel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable String id){
        AccountsModel accountsModel = accountsService.getAccount(UUID.fromString(id));
        return ResponseEntity.ok(accountsModel);
    }

    @PutMapping
    public ResponseEntity<?> updateAccount(@RequestBody UpdateAccountDTO accountDTO){
        AccountsModel accountsModel = accountsService.updateAccount(accountDTO);
        return ResponseEntity.ok(accountsModel);
    }
}
