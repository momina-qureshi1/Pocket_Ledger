
package com.example.pocketledger;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BudgetActivity extends AppCompatActivity {

    TextView budgetAmount, spentAmount;
    TextView remainingAmount, percentageText;
    TextView budgetMessage, monthText;

    EditText budgetInput;
    Button saveBudgetButton;
    ProgressBar budgetProgress;

    DatabaseHelper databaseHelper;

    String currentMonth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_budget);

        // Initialize views

        budgetAmount = findViewById(R.id.budgetAmount);
        spentAmount = findViewById(R.id.spentAmount);
        remainingAmount = findViewById(R.id.remainingAmount);
        percentageText = findViewById(R.id.percentageText);
        budgetMessage = findViewById(R.id.budgetMessage);
        monthText = findViewById(R.id.monthText);

        budgetInput = findViewById(R.id.budgetInput);
        saveBudgetButton = findViewById(R.id.saveBudgetButton);
        budgetProgress = findViewById(R.id.budgetProgress);

        databaseHelper = new DatabaseHelper(this);

        currentMonth = new SimpleDateFormat(
                "MM-yyyy",
                Locale.getDefault()
        ).format(new Date());

        monthText.setText(
                new SimpleDateFormat(
                        "MMMM yyyy",
                        Locale.getDefault()
                ).format(new Date())
        );

        // Save Budget Button

        saveBudgetButton.setOnClickListener(v -> {

            String input = budgetInput.getText()
                    .toString().trim();

            if (input.isEmpty()) {

                budgetInput.setError("Enter your budget");
                return;
            }

            double amount;

            try {
                amount = Double.parseDouble(input);
            } catch (NumberFormatException e) {
                budgetInput.setError("Invalid amount");
                return;
            }

            if (Double.isNaN(amount) ||
                    Double.isInfinite(amount) ||
                    amount <= 0) {

                budgetInput.setError(
                        "Enter a valid positive amount"
                );
                return;
            }

            databaseHelper.saveBudget(
                    amount,
                    currentMonth
            );

            Toast.makeText(
                    this,
                    "Monthly budget saved!",
                    Toast.LENGTH_SHORT
            ).show();

            budgetInput.setText("");

            loadBudget();
        });

        loadBudget();
    }

    private void loadBudget() {

        double budget = databaseHelper.getBudget(currentMonth);

        double spent = databaseHelper.getMonthlyExpenses(
                currentMonth
        );

        budgetAmount.setText("Rs. " + budget);

        spentAmount.setText("Rs. " + spent);

        if (budget <= 0) {

            remainingAmount.setText("Rs. 0");

            percentageText.setText("0% used");

            budgetProgress.setProgress(0);

            budgetMessage.setText(
                    "Set your monthly budget to get started."
            );

            return;
        }

        double remaining = budget - spent;

        int percentage = (int) Math.round(
                (spent / budget) * 100
        );

        int progress = Math.min(100, Math.max(0, percentage));

        budgetProgress.setProgress(progress);

        percentageText.setText(
                percentage + "% used"
        );

        remainingAmount.setText(
                "Rs. " + remaining
        );

        if (remaining < 0) {

            remainingAmount.setTextColor(
                    getColor(R.color.expense)
            );

            budgetMessage.setText(
                    "Warning! You have exceeded your budget."
            );

        } else if (percentage >= 80) {

            remainingAmount.setTextColor(
                    getColor(R.color.expense)
            );

            budgetMessage.setText(
                    "Careful! You have used most of your budget."
            );

        } else {

            remainingAmount.setTextColor(
                    getColor(R.color.income)
            );

            budgetMessage.setText(
                    "Great! You are within your monthly budget."
            );
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (databaseHelper != null) {
            loadBudget();
        }
    }
}
