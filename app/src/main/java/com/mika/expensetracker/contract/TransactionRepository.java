package com.mika.expensetracker.contract;

import com.mika.expensetracker.model.Transaction;

import java.util.List;

public interface TransactionRepository {
    List<Transaction> getAll();

    boolean deleteById(String id);

    boolean insert(Transaction transaction);

    boolean deleteAll();
}
