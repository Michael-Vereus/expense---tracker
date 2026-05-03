package com.mika.expensetracker.controller;

import android.content.Context;
import android.widget.LinearLayout;

import com.mika.expensetracker.contract.UserRepository;
import com.mika.expensetracker.model.User;
import com.mika.expensetracker.repository.SQLiteUserRepo;

import java.util.List;

public class UserController {
    public UserRepository userRepo;
    public UserController(Context context){
        this.userRepo = new SQLiteUserRepo(context);
    }
    public boolean userExists(){
        List<User> userList = userRepo.getAll();
        return !userList.isEmpty();
    }
    public boolean newUser(String username){
        if (username.isEmpty()){return false;}
        return userRepo.insert(new User(username));
    }
    public void delete(){
        userRepo.deleteAll();
    }
}
