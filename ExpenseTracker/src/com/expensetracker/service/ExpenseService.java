package com.expensetracker.service;

import java.util.*;
import com.expensetracker.model.Expense;
import com.expensetracker.util.FileUtil;

public class ExpenseService {

    private List<Expense> expenses = new ArrayList<>();
    private FileUtil fileUtil = new FileUtil();  

    public void addExpense(Expense expense) {
        expenses.add(expense);
        saveExpenses();
    }

    public List<Expense> getExpenses() {
        return expenses;
    }

    public List<Expense> getExpensesByCategory(String category) {
        List<Expense> res = new ArrayList<>();

        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                res.add(e);
            }
        }
        return res;
    }

    public double calculateTotalExpenses() {
        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }
        return total;
    }

    public void loadExpenses() {
        expenses = fileUtil.readFromFile();   
    }

    public void saveExpenses() {
        fileUtil.writeToFile(expenses);      
    }
}