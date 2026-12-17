
package com.example.pocketledger;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddExpenseActivity extends AppCompatActivity {

    EditText titleInput, amountInput;

    Spinner categorySpinner, typeSpinner;

    Button saveButton;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_add_expense);

        titleInput = findViewById(R.id.titleInput);
        amountInput = findViewById(R.id.amountInput);

        categorySpinner = findViewById(R.id.categorySpinner);
        typeSpinner = findViewById(R.id.typeSpinner);

        saveButton = findViewById(R.id.saveButton);

        databaseHelper = new DatabaseHelper(this);

        String[] categories = {
                "Food",
                "Transport",
                "Shopping",
                "Education",
                "Bills",
                "Salary",
                "Other"
        };

        String[] types = {
                "Expense",
                "Income"
        };

        ArrayAdapter<String> categoryAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        categories
                );

        categoryAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        categorySpinner.setAdapter(categoryAdapter);

        ArrayAdapter<String> typeAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        types
                );

        typeAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        typeSpinner.setAdapter(typeAdapter);

        saveButton.setOnClickListener(v -> saveTransaction());
    }

    private void saveTransaction() {

        String title = titleInput.getText().toString().trim();
        String amountString = amountInput.getText().toString().trim();

        if (title.isEmpty() || amountString.isEmpty()) {
            Toast.makeText(this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        double amount;

        try {
            amount = Double.parseDouble(amountString);
        } catch (NumberFormatException e) {
            amount = 0;
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            Toast.makeText(this,
                    "Enter a valid positive amount",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String category = categorySpinner.getSelectedItem().toString();

        String type = typeSpinner.getSelectedItem().toString();

        String date = new SimpleDateFormat(
                "dd-MM-yyyy",
                Locale.getDefault()
        ).format(new Date());

        boolean inserted = databaseHelper.addExpense(
                title,
                category,
                amount,
                type,
                date
        );

        if (inserted) {

            NotificationHelper.showNotification(this);

            Toast.makeText(this,
                    "Transaction saved successfully!",
                    Toast.LENGTH_SHORT).show();

            finish();

        } else {

            Toast.makeText(this,
                    "Error saving transaction",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
