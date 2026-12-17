
package com.example.pocketledger;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView balanceText, incomeText, expenseText;
    Button addButton, statsButton;

    RecyclerView recyclerView;

    DatabaseHelper databaseHelper;
    ExpenseAdapter adapter;
    ArrayList<Expense> expenseList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        NotificationHelper.createChannel(this);

        // Notification Permission
        if (Build.VERSION.SDK_INT >= 33 &&
                ContextCompat.checkSelfPermission(
                        this,
                        Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS},
                    100
            );
        }

        // Initialize Views
        balanceText = findViewById(R.id.balanceText);
        incomeText = findViewById(R.id.incomeText);
        expenseText = findViewById(R.id.expenseText);

        addButton = findViewById(R.id.addButton);
        statsButton = findViewById(R.id.statsButton);

        recyclerView = findViewById(R.id.recyclerView);

        databaseHelper = new DatabaseHelper(this);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        // Add Transaction Button
        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AddExpenseActivity.class
            );
            startActivity(intent);
        });

        // Statistics Button
        statsButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    StatsActivity.class
            );
            startActivity(intent);
        });

        // BOTTOM NAVIGATION
        BottomNavigationView bottomNavigation =
                findViewById(R.id.bottomNavigation);

        bottomNavigation.setSelectedItemId(R.id.nav_home);

        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                return true;
            }

            else if (id == R.id.nav_stats) {
                startActivity(new Intent(
                        MainActivity.this,
                        StatsActivity.class
                ));
                return true;
            }

            else if (id == R.id.nav_add) {
                startActivity(new Intent(
                        MainActivity.this,
                        AddExpenseActivity.class
                ));
                return false;
            }

            else if (id == R.id.nav_budget) {
                startActivity(new Intent(
                        MainActivity.this,
                        BudgetActivity.class
                ));
                return true;
            }

            else if (id == R.id.nav_settings) {
                startActivity(new Intent(
                        MainActivity.this,
                        SettingsActivity.class
                ));
                return true;
            }

            return false;
        });

        // Load Dashboard Data
        loadData();
    }


    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        double income = databaseHelper.getTotal("Income");
        double expense = databaseHelper.getTotal("Expense");

        balanceText.setText("Rs. " + (income - expense));
        incomeText.setText("Rs. " + income);
        expenseText.setText("Rs. " + expense);

        expenseList = databaseHelper.getAllExpenses();

        adapter = new ExpenseAdapter(
                this,
                expenseList,
                databaseHelper
        );

        recyclerView.setAdapter(adapter);
    }
}
