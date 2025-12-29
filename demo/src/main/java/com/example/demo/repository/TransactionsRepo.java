package com.example.demo.repository;

import com.example.demo.model.TransactionsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public interface TransactionsRepo extends JpaRepository<TransactionsModel, UUID> {

    @Query("select t from TransactionsModel t where (:category_id is null or t.categoriesModel.id = :category_id) and (:start is null or :end is null or t.created_at between :start and :end)")
    List<TransactionsModel> getTransactionsByFilter(UUID category_id, Date start, Date end);
}
