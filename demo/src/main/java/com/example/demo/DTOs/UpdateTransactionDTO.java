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

public class UpdateTransactionDTO {
    private String id, user_id, category_id, account_id, type, description;
    private double amount;
    private Date transaction_date;
}
