package com.mika.expensetracker.contract;

import com.mika.expensetracker.model.Transaction;
import com.mika.expensetracker.model.User;

import java.util.List;

public interface UserRepository {
    List<User> getAll();
    boolean insert(User user);

    void deleteAll();
}
