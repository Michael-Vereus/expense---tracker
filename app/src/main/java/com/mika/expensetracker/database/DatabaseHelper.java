package com.mika.expensetracker.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "expense.db";
    private static final int DB_VERSION = 2;

    private static final String TABLE_TRANSACTIONS =
            "CREATE TABLE transactions (" +
                    "transaction_id    TEXT    PRIMARY KEY, " +
                    "transaction_name  TEXT    NOT NULL, " +
                    "amount            INTEGER NOT NULL DEFAULT 0, " +
                    "transaction_type  TEXT    NOT NULL, " +
                    "date              INTEGER NOT NULL" +
                    ");";

    private static final String TABLE_USER =
            "CREATE TABLE user (" +
                    "user_id    TEXT    PRIMARY KEY," +
                    "username   TEXT" +
            ");";

    private static final String DROP_USER = "DROP TABLE IF EXISTS user";

    private static final String DROP_TRANSACTIONS = "DROP TABLE IF EXISTS transactions";
    public DatabaseHelper(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_TRANSACTIONS);
        db.execSQL(TABLE_USER);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(DROP_TRANSACTIONS);
        db.execSQL(DROP_USER);
        onCreate(db);
    }
}
