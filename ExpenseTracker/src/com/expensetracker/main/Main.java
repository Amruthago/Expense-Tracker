package com.expensetracker.main;

import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseService;

import java.util.*;

public class Main {

    private static ExpenseService service = new ExpenseService();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        service.loadExpenses();

        while (true) {
            showMenu();

            try {
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                handleUserChoice(choice);

            } catch (InputMismatchException e) {
                System.out.println("Invalid input.");
                sc.nextLine();
            }
        }
    }

    public static void showMenu() {
        System.out.println("\nExpense Tracker Menu:");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Expenses by Category");
        System.out.println("4. Calculate Total Expenses");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void handleUserChoice(int choice) {

        switch (choice) {

            case 1:
                try {
                    System.out.print("Enter description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter category: ");
                    String cat = sc.nextLine();

                    Expense e = new Expense(desc, amt, cat);
                    service.addExpense(e);

                    System.out.println("Expense added.");

                } catch (Exception e) {
                    System.out.println("Invalid input.");
                    sc.nextLine();
                }
                break;

            case 2:
                List<Expense> all = service.getExpenses();

                if (all.isEmpty()) {
                    System.out.println("No expenses found.");
                } else {
                    System.out.println("All Expenses:");
                    for (Expense e : all) {
                        System.out.println(e);
                    }
                }
                break;

            case 3:
                System.out.print("Enter category: ");
                String cat = sc.nextLine();

                List<Expense> filtered = service.getExpensesByCategory(cat);

                if (filtered.isEmpty()) {
                    System.out.println("No expenses found.");
                } else {
                    for (Expense e : filtered) {
                        System.out.println(e);
                    }
                }
                break;

            case 4:
                double total = service.calculateTotalExpenses();
                System.out.println("Total Expenses: " + total);
                break;

            case 5:
                System.out.println("Goodbye!");
                System.exit(0);

            default:
                System.out.println("Invalid choice.");
        }
    }
}