package com.example.demo.controller;


import com.example.demo.DTOs.CreateTransactionDTO;
import com.example.demo.DTOs.CreateTransactionResponseDTO;
import com.example.demo.DTOs.SuccessMsgDTO;
import com.example.demo.DTOs.UpdateTransactionDTO;
import com.example.demo.model.TransactionsModel;
import com.example.demo.service.TransactionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/transaction")
public class TransactionsController {

    @Autowired
    TransactionsService transactionsService;
    @PostMapping
    public ResponseEntity<?> createTransaction(@RequestBody CreateTransactionDTO createTransactionDTO){
        CreateTransactionResponseDTO responseDTO = transactionsService.createTransaction(createTransactionDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTransaction(@PathVariable String id){
        CreateTransactionResponseDTO responseDTO = transactionsService.getTransaction(UUID.fromString(id));
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping
    public ResponseEntity<?> updateTransaction(@RequestBody UpdateTransactionDTO transactionDTO){
        CreateTransactionResponseDTO responseDTO = transactionsService.updateTransaction(transactionDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getTransactions(
            @RequestParam(name = "category_id", required = false) String category_id,
            @RequestParam(name = "start", required = false) String start,
            @RequestParam(name = "end", required = false) String end
    ){
        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);
        List<TransactionsModel> transactionsModels = transactionsService.getTransactions(category_id, Date.from(startDate.atStartOfDay(ZoneId.systemDefault()).toInstant()), Date.from(endDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
        return ResponseEntity.ok(transactionsModels);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTransaction(@PathVariable String id){
        SuccessMsgDTO msgDTO = transactionsService.deleteTransaction(UUID.fromString(id));
        return ResponseEntity.ok(msgDTO);
    }
}
