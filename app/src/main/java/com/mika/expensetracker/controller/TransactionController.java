package com.mika.expensetracker.controller;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.github.mikephil.charting.data.PieEntry;
import com.mika.expensetracker.contract.TransactionRepository;
import com.mika.expensetracker.model.Transaction;
import com.mika.expensetracker.model.TransactionType;
import com.mika.expensetracker.repository.MemoryTransactionRepo;
import com.mika.expensetracker.repository.SQLiteTransactionRepo;
import com.mika.expensetracker.utility.DailySummary;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class TransactionController extends AndroidViewModel {
    private TransactionRepository transactionRepository;
    private final MutableLiveData<List<Transaction>> transactionLiveData;
    public TransactionController(Application application){
        super(application);
        transactionRepository = new SQLiteTransactionRepo(application);
        transactionLiveData   = new MutableLiveData<>();
        // Seed the initial state immediately
        transactionLiveData.setValue(transactionRepository.getAll());
    }

    public LiveData<List<Transaction>> getTransactionLiveData() {
        return transactionLiveData;
    }
    public List<Transaction> getTransactionList(){
        return transactionRepository.getAll();
    }
    public String deleteTransaction(String id){
        boolean returnStatus = transactionRepository.deleteById(id);
        notifyChange();
        if (returnStatus){ return "Deleted Successfully";}
        return "Failed to Delete";
    }

    public String addTransaction(Transaction transaction){
        if (transaction.getTransaction_name().length() < 3){return "Transaction name must be more than 3 char";}
        if (transaction.getAmount() <= 0){return "Amount can't be zero or lower";}
        boolean returnStatus = transactionRepository.insert(transaction);
        notifyChange();
        if (returnStatus){ return "Added Successfully";}
        return "Failed to Add";
    }

    public String deleteAllTransactions(){
        String status = transactionRepository.deleteAll() ? "Successfully Deleted" : "Failed to Delete";
        notifyChange();
        return status;
    }

    public List<DailySummary> getLast7DaysTotal(){
        final long MS_PER_DAY = 24L * 60 * 60 * 1000;
        SimpleDateFormat sdf = new SimpleDateFormat("EEE", Locale.getDefault()); // "Mon", "Tue", etc.

        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);

        long todayMidnight  = cal.getTimeInMillis();
        long startMidnight  = todayMidnight - (6L * MS_PER_DAY);
        long endOfToday     = todayMidnight + MS_PER_DAY - 1;

        int[] dailyTotals = new int[7];
        String[] dayLabels = new String[7];

        for (int i = 0; i < 7; i++) {
            dayLabels[i] = sdf.format(new Date(startMidnight + (long) i * MS_PER_DAY));
        }

        List<Transaction> all = transactionLiveData.getValue();
        if (all != null) {
            for (Transaction t : all) {
                long txTime = t.getDate().getTime();
                if (t.getTransactionType().equals(TransactionType.REVENUE)) continue;
                if (txTime >= startMidnight && txTime <= endOfToday) {
                    int dayIndex = (int) ((txTime - startMidnight) / MS_PER_DAY);
                    dailyTotals[dayIndex] += t.getAmount();
                }
            }
        }

        List<DailySummary> result = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            result.add(new DailySummary(dayLabels[i], dailyTotals[i]));
        }
        return result;
    }
    private void notifyChange() {
        transactionLiveData.setValue(transactionRepository.getAll());
    }
    public List<PieEntry> getStatForPieChart(){
        List<Transaction> listOfTransaction = getTransactionList();

        float totalExpenses = 0;
        float totalRevenue = 0;

        for (Transaction t : listOfTransaction) {
            if (t.getTransactionType().equals(TransactionType.REVENUE)) {
                totalRevenue += t.getAmount();
            } else {
                // Crucial: Only add to expenses if it's NOT revenue
                totalExpenses += t.getAmount();
            }
        }

        float netProfit = totalRevenue - totalExpenses;

        List<PieEntry> entries = new ArrayList<>();

        // Ensure we don't add negative values to a Pie Chart (it looks messy)
        if (netProfit > 0) {
            entries.add(new PieEntry(netProfit, "Net Profit"));
        }

        entries.add(new PieEntry(totalExpenses, "Total Expenses"));

        return entries;
    }

    @Override
    protected void onCleared() {
        super.onCleared();
    }
}
