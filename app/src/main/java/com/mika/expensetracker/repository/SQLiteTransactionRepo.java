package com.mika.expensetracker.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.mika.expensetracker.contract.TransactionRepository;
import com.mika.expensetracker.database.DatabaseHelper;
import com.mika.expensetracker.model.Transaction;
import com.mika.expensetracker.model.TransactionType;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class SQLiteTransactionRepo implements TransactionRepository {

    SQLiteDatabase db ;
    private final DatabaseHelper dbHelper;

    public SQLiteTransactionRepo(Context context) {
        this.dbHelper = new DatabaseHelper(context);
        this.db =  dbHelper.getWritableDatabase();
        if (getAll().isEmpty()){seed();}
    }

    // ─── Column name constants ────────────────────────────────────────────────
    private static final String TABLE      = "transactions";
    private static final String COL_TRANS_ID = "transaction_id";
    private static final String COL_TRANS_NAME = "transaction_name";
    private static final String COL_AMOUNT = "amount";
    private static final String COL_TRANS_TYPE = "transaction_type";
    private static final String COL_DATE   = "date";

    // ─── Contract implementations ─────────────────────────────────────────────

    @Override
    public List<Transaction> getAll() {
        List<Transaction> list = new ArrayList<>();

        Cursor cursor = this.db.rawQuery("SELECT * FROM " + TABLE + " ORDER BY " + COL_DATE + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Transaction t = cursorToTransaction(cursor);
                list.add(t);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }

    @Override
    public boolean insert(Transaction transaction) {

        ContentValues values = new ContentValues();
        values.put(COL_TRANS_ID,     transaction.getTransaction_id());
        values.put(COL_TRANS_NAME,   transaction.getTransaction_name());
        values.put(COL_AMOUNT, transaction.getAmount());
        values.put(COL_TRANS_TYPE,   transaction.getTransactionType().name()); // enum → "REVENUE" / "EXPENSES"
        values.put(COL_DATE,   transaction.getDate().getTime());         // Date → long ms

        long rowsAffected = this.db.insert(TABLE, null, values);

        return rowsAffected != -1; // this.db.insert() returns -1 on failure
    }

    @Override
    public boolean deleteById(String id) {

        int rowsAffected = this.db.delete(TABLE, COL_TRANS_ID + " = ?", new String[]{id});

        return rowsAffected > 0;
    }

    @Override
    public boolean deleteAll() {

        int rowsAffected = this.db.delete(TABLE, null, null); // null whereClause = delete everything

        return rowsAffected >= 0; // even 0 rows deleted is still a success (table was already empty)
    }

    // ─── Private helper ───────────────────────────────────────────────────────

    private Transaction cursorToTransaction(Cursor cursor) {
        Transaction t = new Transaction();

        t.setTransaction_id(cursor.getString(cursor.getColumnIndexOrThrow(COL_TRANS_ID)));
        t.setTransaction_name(cursor.getString(cursor.getColumnIndexOrThrow(COL_TRANS_NAME)));
        t.setAmount(cursor.getInt(cursor.getColumnIndexOrThrow(COL_AMOUNT)));
        t.setDate(new Date(cursor.getLong(cursor.getColumnIndexOrThrow(COL_DATE)))); // long ms → Date
        t.setTransactionType(
                TransactionType.valueOf(cursor.getString(cursor.getColumnIndexOrThrow(COL_TRANS_TYPE))) // "REVENUE" → enum
        );

        return t;
    }
    private void seed(){
        Calendar cal = Calendar.getInstance();

        Date today = cal.getTime();

        cal.add(Calendar.DAY_OF_YEAR, -1);
        Date yesterday = cal.getTime(); // yesterday

        cal.setTime(today);
        cal.add(Calendar.DAY_OF_YEAR, -2);
        Date twoDaysAgo = cal.getTime(); // 2 days ago

        cal.setTime(today);
        cal.add(Calendar.DAY_OF_YEAR, -3);
        Date threeDaysAgo = cal.getTime(); // 3 days ago


        insert(Transaction.mock(TransactionType.REVENUE, "Salary", 5000000, twoDaysAgo));
        insert(Transaction.mock(TransactionType.EXPENSES, "Rent", 2000000, twoDaysAgo));
        insert(Transaction.mock(TransactionType.EXPENSES, "Dinner", 500000, yesterday));
        insert(Transaction.mock(TransactionType.EXPENSES, "Clothes", 300000, threeDaysAgo));
        insert(Transaction.mock(TransactionType.EXPENSES, "Gas", 50000, today));
    }
}