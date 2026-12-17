
package com.example.pocketledger;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "PocketLedger.db";
    private static final int DATABASE_VERSION = 2;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String query = "CREATE TABLE expenses (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT," +
                "category TEXT," +
                "amount REAL," +
                "type TEXT," +
                "date TEXT)";

        db.execSQL(query);

        // ADD BUDGET TABLE HERE

        String budgetQuery = "CREATE TABLE budgets (" +
                "month TEXT PRIMARY KEY," +
                "amount REAL)";

        db.execSQL(budgetQuery);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion, int newVersion) {

        if (oldVersion < 2) {

            db.execSQL(
                    "CREATE TABLE IF NOT EXISTS budgets (" +
                            "month TEXT PRIMARY KEY," +
                            "amount REAL)"
            );
        }
    }

    public boolean addExpense(String title, String category,
                              double amount, String type, String date) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("category", category);
        values.put("amount", amount);
        values.put("type", type);
        values.put("date", date);

        long result = db.insert("expenses", null, values);

        return result != -1;
    }

    public ArrayList<Expense> getAllExpenses() {

        ArrayList<Expense> list = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM expenses ORDER BY id DESC",
                null
        );

        if (cursor.moveToFirst()) {
            do {
                Expense expense = new Expense(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getDouble(3),
                        cursor.getString(4),
                        cursor.getString(5)
                );

                list.add(expense);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return list;
    }

    public double getTotal(String type) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT SUM(amount) FROM expenses WHERE type=?",
                new String[]{type}
        );

        double total = 0;

        if (cursor.moveToFirst() && !cursor.isNull(0)) {
            total = cursor.getDouble(0);
        }

        cursor.close();

        return total;
    }

    public boolean deleteExpense(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                "expenses",
                "id=?",
                new String[]{String.valueOf(id)}
        );

        return result > 0;
    }

        public void saveBudget(double amount, String month) {

            SQLiteDatabase db = this.getWritableDatabase();

            ContentValues values = new ContentValues();

            values.put("amount", amount);
            values.put("month", month);

            db.insertWithOnConflict(
                    "budgets",
                    null,
                    values,
                    SQLiteDatabase.CONFLICT_REPLACE
            );

        }

        public double getBudget(String month) {

            SQLiteDatabase db = this.getReadableDatabase();

            Cursor cursor = db.rawQuery(
                    "SELECT amount FROM budgets WHERE month=?",
                    new String[]{month}
            );

            double budget = 0;

            if (cursor.moveToFirst()) {
                budget = cursor.getDouble(0);
            }

            cursor.close();

            return budget;
        }

        public double getMonthlyExpenses(String month) {

            SQLiteDatabase db = this.getReadableDatabase();

            Cursor cursor = db.rawQuery(
                    "SELECT SUM(amount) FROM expenses " +
                            "WHERE type='Expense' AND substr(date, 4, 7)=?",
                    new String[]{month}
            );

            double total = 0;

            if (cursor.moveToFirst() && !cursor.isNull(0)) {
                total = cursor.getDouble(0);
            }

            cursor.close();

            return total;
        }

    }

