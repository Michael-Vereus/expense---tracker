package com.mika.expensetracker.model;

import com.mika.expensetracker.utility.ByteConverter;

import java.security.SecureRandom;

public class User {
    private String user_id;
    private String username;

    public User(){

    }
    public User(String username){
        this.user_id = generateHexId();
        this.username = username;
    }
    public String generateHexId() {
        SecureRandom random = new SecureRandom();
        byte[] bytes = new byte[4]; // 4 bytes = 8 hex chars
        random.nextBytes(bytes);

        return ByteConverter.bytesToString(bytes);
    }

    // getter n setter


    public String getUsername() {
        return username;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
