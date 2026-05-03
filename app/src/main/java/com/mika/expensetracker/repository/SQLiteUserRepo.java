package com.mika.expensetracker.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.mika.expensetracker.contract.UserRepository;
import com.mika.expensetracker.database.DatabaseHelper;
import com.mika.expensetracker.model.Transaction;
import com.mika.expensetracker.model.TransactionType;
import com.mika.expensetracker.model.User;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class SQLiteUserRepo implements UserRepository {
    SQLiteDatabase db ;
    private final DatabaseHelper dbHelper;

    public SQLiteUserRepo(Context context) {
        this.dbHelper = new DatabaseHelper(context);
        this.db =  dbHelper.getWritableDatabase();
    }

    private static final String TABLE      = "user";
    private static final String COL_USER_ID = "user_id";
    private static final String COL_USERNAME = "username";

    @Override
    public List<User> getAll() {
        Cursor cursor = this.db.rawQuery("SELECT * FROM " + TABLE , null);
        List<User> list = new ArrayList<>();

        if (cursor.moveToFirst()) {
            do {
                com.mika.expensetracker.model.User user = cursorToUser(cursor);
                list.add(user);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }

    @Override
    public boolean insert(User user) {
        ContentValues values = new ContentValues();
        values.put(COL_USER_ID,     user.getUser_id());
        values.put(COL_USERNAME,   user.getUsername());

        long rowsAffected = this.db.insert(TABLE, null, values);

        return rowsAffected != -1;
    }

    @Override
    public void deleteAll() {
        this.db.delete(TABLE, null, null);
    }

    private User cursorToUser(Cursor cursor) {
        User t = new User();

        t.setUser_id(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_ID)));
        t.setUsername(cursor.getString(cursor.getColumnIndexOrThrow(COL_USERNAME)));

        return t;
    }
}
