package com.expensetracker.util;

import com.expensetracker.model.Expense;
import java.io.*;
import java.util.*;

public class FileUtil {

    private final String FILE_NAME = "expenses.csv";

    public List<Expense> readFromFile() {
        List<Expense> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {
                try {
                    list.add(Expense.parseExpense(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid CSV: " + line);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }

        return list;
    }

    public void writeToFile(List<Expense> expenses) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Expense e : expenses) {
                bw.write(e.toCSV());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}