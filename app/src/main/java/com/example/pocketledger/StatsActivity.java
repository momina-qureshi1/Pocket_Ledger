
package com.example.pocketledger;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StatsActivity extends AppCompatActivity {

    TextView totalIncome, totalExpense, totalBalance;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_stats);

        totalIncome = findViewById(R.id.totalIncome);
        totalExpense = findViewById(R.id.totalExpense);
        totalBalance = findViewById(R.id.totalBalance);

        databaseHelper = new DatabaseHelper(this);

        double income = databaseHelper.getTotal("Income");
        double expense = databaseHelper.getTotal("Expense");

        totalIncome.setText("Rs. " + income);
        totalExpense.setText("Rs. " + expense);

        totalBalance.setText(
                "Rs. " + (income - expense)
        );
    }
}
