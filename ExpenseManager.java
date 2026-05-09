/*
    Handles:
    -Storing expenses
    -displaying expenses
    -calculating total expenses
    saving/loading CSV data
*/

import java.io.*;
import java.util.*;

public class ExpenseManager {
    private ArrayList<Expense> expenses;
    private final String FILE_NAME = "expenses.csv";

    public ExpenseManager(){
        expenses = new ArrayList<>();
        loadExpenses();
    }

    public void addExpense(String category, String description, double amount){
        Expense expense = new Expense(category, description, amount);
        expenses.add(expense);
        saveExpenses();
    }

    public void displayExpenses(){
        if(expenses.isEmpty()){
            System.out.println("No expenses recorded.");
            return;
        }
        for(Expense expense : expenses){
            System.out.println(expense);
        }
    }
    public double calculateTotal(){
        double total = 0;
        for(Expense expense : expenses){
            total += expense.getamount();
        }
        return total;
    }

    private void saveExpenses(){
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for(Expense expense : expenses){
                writer.println(expense.getcategory() + "," + expense.getdescription() + "," + expense.getamount());
            }
        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }
    private void loadExpenses(){
        File file = new File(FILE_NAME);

        if(!file.exists()){
            return;
        }
        try (Scanner scan = new Scanner(file)){
            while(scan.hasNextLine()){
                String line = scan.nextLine();
                String[] parts = line.split(",");
                if(parts.length == 3){
                    String category = parts[0];
                    String description = parts[1];
                    double amount = Double.parseDouble(parts[2]);
                    expenses.add(new Expense(category, description, amount));
                }
            }
        }catch (IOException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
    }

    public void searchExpenses(String keyword){

        boolean found = false;
        for(Expense expense : expenses){
            if(expense.getdescription().toLowerCase().contains(keyword.toLowerCase()) ||
               expense.getcategory().toLowerCase().contains(keyword.toLowerCase())){
                System.out.println(expense);
                found = true;
            }
        }
        if(!found){
            System.out.println("No expenses found matching: " + keyword);
        }        
    }

}
