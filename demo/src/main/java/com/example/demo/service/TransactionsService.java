package com.example.demo.service;

import com.example.demo.DTOs.CreateTransactionDTO;
import com.example.demo.DTOs.CreateTransactionResponseDTO;
import com.example.demo.DTOs.SuccessMsgDTO;
import com.example.demo.DTOs.UpdateTransactionDTO;
import com.example.demo.model.TransactionsModel;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public interface TransactionsService {
    public CreateTransactionResponseDTO createTransaction(CreateTransactionDTO createTransactionDTO);
    public CreateTransactionResponseDTO getTransaction(UUID id);
   public CreateTransactionResponseDTO updateTransaction(UpdateTransactionDTO updateTransactionDTO);
    public SuccessMsgDTO deleteTransaction(UUID id);
    public List<TransactionsModel> getTransactions(String category_id, Date start, Date end);

}
