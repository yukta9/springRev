package com.example.demo.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class CreateTransactionDTO {
    private double amount;
    private String user_id, account_id, category_id, type, description, created_by;
    private Date transaction_date;
}
