package com.example.demo.DTOs;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class UpdateAccountDTO {
    private String id, name;
    private double balance;
    private int active;
}
