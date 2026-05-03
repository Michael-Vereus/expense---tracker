package com.mika.expensetracker.repository;

import com.mika.expensetracker.contract.TransactionRepository;
import com.mika.expensetracker.model.Transaction;
import com.mika.expensetracker.model.TransactionType;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class MemoryTransactionRepo implements TransactionRepository {

    List<Transaction> transactionList;
    public MemoryTransactionRepo(){
        transactionList = new ArrayList<>();
        seed();
    }
    @Override
    public List<Transaction> getAll() {
        return transactionList;
    }

    @Override
    public boolean deleteById(String id) {
        boolean status  = false;
        status = transactionList.removeIf(transaction -> transaction.getTransaction_id().equalsIgnoreCase(id));
//        ignore this
//        for ( Transaction t : transactionList  ) {
//            if (t.getTransaction_id().equalsIgnoreCase(id)){
//                status = transactionList.remove(t);
//            }
//        }
        return status;
    }

    @Override
    public boolean insert(Transaction transaction) {
        return transactionList.add(transaction);
    }

    @Override
    public boolean deleteAll() {
        transactionList.clear();
        return false;
    }
    private void seed(){
        Calendar cal = Calendar.getInstance();

        Date today = cal.getTime();

        cal.add(Calendar.DAY_OF_YEAR, -1);
        Date yesterday = cal.getTime(); // Apr 29

        cal.setTime(today);
        cal.add(Calendar.DAY_OF_YEAR, -2);
        Date twoDaysAgo = cal.getTime(); // Apr 28

        cal.setTime(today);
        cal.add(Calendar.DAY_OF_YEAR, -3);
        Date threeDaysAgo = cal.getTime(); // Apr 27

        transactionList.add(Transaction.mock(TransactionType.REVENUE,  "Daily Salary", 100000, yesterday));
        transactionList.add(Transaction.mock(TransactionType.EXPENSES, "Gas",           15000, yesterday));
        transactionList.add(Transaction.mock(TransactionType.EXPENSES, "Food",          40000, twoDaysAgo));
        transactionList.add(Transaction.expenses("Snack",    35000));   // today
        transactionList.add(Transaction.revenue("Settlement", 10000));   // today
        transactionList.add(Transaction.expenses("Clothes",  150000));  // today
        transactionList.add(Transaction.mock(TransactionType.REVENUE,  "Bonus Salary", 300000, threeDaysAgo));
        transactionList.add(Transaction.expenses("Gas",       40000));  // today
        transactionList.add(Transaction.revenue("Gift Card",  100000)); // today
        transactionList.add(Transaction.mock(TransactionType.EXPENSES, "Movies", 90000, twoDaysAgo));
    }
}
