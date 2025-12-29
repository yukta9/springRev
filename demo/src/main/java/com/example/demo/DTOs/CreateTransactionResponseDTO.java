package com.example.demo.DTOs;

import com.example.demo.model.AccountsModel;
import com.example.demo.model.CategoriesModel;
import com.example.demo.model.UserModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.Date;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class CreateTransactionResponseDTO {
    private String id, type, description;
    private double amount;
    private Date transaction_date;
    private Timestamp created_at, updated_at;
    private UserModel userModel;
    private CategoriesModel categoriesModel;
    private AccountsModel accountsModel;
}
