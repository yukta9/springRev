package com.example.demo.service.impl;

import com.example.demo.DTOs.CreateTransactionDTO;
import com.example.demo.DTOs.CreateTransactionResponseDTO;
import com.example.demo.DTOs.SuccessMsgDTO;
import com.example.demo.DTOs.UpdateTransactionDTO;
import com.example.demo.model.AccountsModel;
import com.example.demo.model.CategoriesModel;
import com.example.demo.model.TransactionsModel;
import com.example.demo.model.UserModel;
import com.example.demo.repository.AccountsRepo;
import com.example.demo.repository.CategoriesRepo;
import com.example.demo.repository.TransactionsRepo;
import com.example.demo.repository.UserRepo;
import com.example.demo.service.TransactionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.UUID;


@Service
public class TransactionService_impl implements TransactionsService {
    @Autowired
    UserRepo userRepo;
    @Autowired
    AccountsRepo accountsRepo;
    @Autowired
    TransactionsRepo transactionsRepo;
    @Autowired
    CategoriesRepo categoriesRepo;
    @Override
    public CreateTransactionResponseDTO createTransaction(CreateTransactionDTO createTransactionDTO) {
        TransactionsModel transactionsModel = new TransactionsModel();
        transactionsModel.setAmount(createTransactionDTO.getAmount());
        transactionsModel.setType(createTransactionDTO.getType());
        transactionsModel.setDescription(createTransactionDTO.getDescription());
        transactionsModel.setCreated_by(createTransactionDTO.getCreated_by());
        transactionsModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        transactionsModel.setUpdated_at(new Timestamp(System.currentTimeMillis()));
        transactionsModel.setTransaction_date(createTransactionDTO.getTransaction_date());
        UserModel userModel = userRepo.findById(UUID.fromString(createTransactionDTO.getUser_id())).orElseThrow(() -> new RuntimeException());
        transactionsModel.setUserModel(userModel);
        CategoriesModel categoriesModel = categoriesRepo.findById(UUID.fromString(createTransactionDTO.getCategory_id())).orElseThrow(() -> new RuntimeException());
        transactionsModel.setCategoriesModel(categoriesModel);
        AccountsModel accountsModel = accountsRepo.findById(UUID.fromString(createTransactionDTO.getAccount_id())).orElseThrow(() -> new RuntimeException());
        transactionsModel.setAccountsModel(accountsModel);
        transactionsRepo.save(transactionsModel);
        CreateTransactionResponseDTO responseDTO = new CreateTransactionResponseDTO(transactionsModel.getId().toString(), transactionsModel.getType(), transactionsModel.getDescription(), transactionsModel.getAmount(), transactionsModel.getTransaction_date(), transactionsModel.getCreated_at(), transactionsModel.getUpdated_at(), transactionsModel.getUserModel(), transactionsModel.getCategoriesModel(), transactionsModel.getAccountsModel());
        return responseDTO;
    }

    @Override
    public CreateTransactionResponseDTO getTransaction(UUID id) {
        TransactionsModel transactionsModel = transactionsRepo.findById(id).orElseThrow(() -> new RuntimeException());
        CreateTransactionResponseDTO responseDTO = new CreateTransactionResponseDTO(transactionsModel.getId().toString(), transactionsModel.getType(), transactionsModel.getDescription(), transactionsModel.getAmount(), transactionsModel.getTransaction_date(), transactionsModel.getCreated_at(), transactionsModel.getUpdated_at(), transactionsModel.getUserModel(), transactionsModel.getCategoriesModel(), transactionsModel.getAccountsModel());
        return responseDTO;
    }


    @Override
    public CreateTransactionResponseDTO updateTransaction(UpdateTransactionDTO updateTransactionDTO) {
        TransactionsModel transactionsModel = transactionsRepo.findById(UUID.fromString(updateTransactionDTO.getId())).orElseThrow(() -> new RuntimeException());
        transactionsModel.setType(updateTransactionDTO.getType());
        transactionsModel.setDescription(updateTransactionDTO.getDescription());
        transactionsModel.setAmount(updateTransactionDTO.getAmount());
        transactionsModel.setTransaction_date(updateTransactionDTO.getTransaction_date());
        transactionsModel.setUpdated_at(new Timestamp(System.currentTimeMillis()));
        UserModel userModel = userRepo.findById(UUID.fromString(updateTransactionDTO.getUser_id())).orElseThrow(() -> new RuntimeException());
        transactionsModel.setUserModel(userModel);
        CategoriesModel categoriesModel = categoriesRepo.findById(UUID.fromString(updateTransactionDTO.getCategory_id())).orElseThrow(() -> new RuntimeException());
        transactionsModel.setCategoriesModel(categoriesModel);
        AccountsModel accountsModel = accountsRepo.findById(UUID.fromString(updateTransactionDTO.getAccount_id())).orElseThrow(() -> new RuntimeException());
        transactionsModel.setAccountsModel(accountsModel);
        transactionsRepo.save(transactionsModel);
        CreateTransactionResponseDTO responseDTO = new CreateTransactionResponseDTO(transactionsModel.getId().toString(), transactionsModel.getType(), transactionsModel.getDescription(), transactionsModel.getAmount(), transactionsModel.getTransaction_date(), transactionsModel.getCreated_at(), transactionsModel.getUpdated_at(), transactionsModel.getUserModel(), transactionsModel.getCategoriesModel(), transactionsModel.getAccountsModel());
        return responseDTO;
    }

    @Override
    public SuccessMsgDTO deleteTransaction(UUID id) {
        transactionsRepo.deleteById(id);
        return  new SuccessMsgDTO("Deleted successfully");
    }

    @Override
    public List<TransactionsModel> getTransactions(String category_id, Date start, Date end) {
        if(category_id == null && start == null && end == null){
            List<TransactionsModel> transactionsModels = transactionsRepo.findAll();
            return transactionsModels;
        }
        List<TransactionsModel> transactionsModels = transactionsRepo.getTransactionsByFilter(category_id != null ? UUID.fromString(category_id) : null, start, end);
        return transactionsModels;
    }
}
