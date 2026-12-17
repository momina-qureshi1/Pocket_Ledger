
package com.example.pocketledger;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import java.util.ArrayList;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Expense> expenseList;
    private DatabaseHelper databaseHelper;

    public ExpenseAdapter(Context context,
                          ArrayList<Expense> expenseList,
                          DatabaseHelper databaseHelper) {
        this.context = context;
        this.expenseList = expenseList;
        this.databaseHelper = databaseHelper;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                         int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_expense, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,
                                 int position) {

        Expense expense = expenseList.get(position);

        holder.title.setText(expense.getTitle());
        holder.category.setText(expense.getCategory());
        holder.date.setText(expense.getDate());

        String sign = expense.getType().equals("Income") ? "+" : "-";

        holder.amount.setText(
                sign + " Rs. " + expense.getAmount()
        );

        holder.amount.setTextColor(
                context.getColor(
                        expense.getType().equals("Income")
                                ? R.color.income
                                : R.color.expense
                )
        );

        holder.itemView.setOnLongClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setTitle("Delete Transaction")
                    .setMessage("Do you want to delete this transaction?")
                    .setPositiveButton("Delete", (dialog, which) -> {

                        databaseHelper.deleteExpense(expense.getId());

                        int currentPosition = holder.getBindingAdapterPosition();

                        if (currentPosition != RecyclerView.NO_POSITION) {
                            expenseList.remove(currentPosition);
                            notifyItemRemoved(currentPosition);
                        }

                    })
                    .setNegativeButton("Cancel", null)
                    .show();

            return true;
        });
    }

    @Override
    public int getItemCount() {
        return expenseList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView title, category, amount, date;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.expenseTitle);
            category = itemView.findViewById(R.id.expenseCategory);
            amount = itemView.findViewById(R.id.expenseAmount);
            date = itemView.findViewById(R.id.expenseDate);
        }
    }
}
