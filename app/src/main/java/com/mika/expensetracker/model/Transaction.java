package com.mika.expensetracker.model;

import com.mika.expensetracker.utility.ByteConverter;

import java.security.SecureRandom;
import java.util.Date;

public class Transaction {
    private Date date;
    private String transaction_id;
    private String transaction_name;
    private int amount;
    private TransactionType transactionType;

    public Transaction(){}

    public Transaction(String transaction_name, int amount){
        this.date = new Date();
        this.transaction_name = transaction_name;
        this.amount = amount;
        this.transaction_id = generateHexId();
    }

    public static Transaction revenue(String transaction_name, int amount){
        Transaction revenue = new Transaction(transaction_name, amount);
        revenue.setTransactionType(TransactionType.REVENUE);
        return revenue;
    }

    public static Transaction expenses(String transaction_name, int amount){
        Transaction revenue = new Transaction(transaction_name, amount);
        revenue.setTransactionType(TransactionType.EXPENSES);
        return revenue;
    }
    public static Transaction mock(TransactionType type, String transaction_name, int amount, Date date){
        Transaction revenue = new Transaction(transaction_name, amount);
        revenue.setTransactionType(type);
        revenue.setDate(date);
        return revenue;
    }

    public String generateHexId() {
        SecureRandom random = new SecureRandom();
        byte[] bytes = new byte[10]; // 7 bytes = 20 hex chars
        random.nextBytes(bytes);

        return ByteConverter.bytesToString(bytes);
    }

    // ignore getter n setter
    public Date getDate() {
        return date;
    }

    public int getAmount() {
        return amount;
    }

    public String getTransaction_id() {
        return transaction_id;
    }

    public String getTransaction_name() {
        return transaction_name;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setTransaction_id(String transaction_id) {
        this.transaction_id = transaction_id;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setTransaction_name(String transaction_name) {
        this.transaction_name = transaction_name;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }
}
