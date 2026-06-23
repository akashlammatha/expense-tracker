package org.example.expensetracker.service;

import org.example.expensetracker.entity.Expense;
import org.example.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    // Create Expense
    public Expense saveExpense(Expense expense) {
        return repository.save(expense);
    }

    // Get All Expenses
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // Get Expense By ID
    public Expense getExpenseById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update Expense
    public Expense updateExpense(Long id, Expense expense) {

        Expense existingExpense =
                repository.findById(id).orElse(null);

        if (existingExpense != null) {

            existingExpense.setTitle(expense.getTitle());
            existingExpense.setAmount(expense.getAmount());
            existingExpense.setCategory(expense.getCategory());

            return repository.save(existingExpense);
        }

        return null;
    }

    // Delete Expense
    public String deleteExpense(Long id) {

        repository.deleteById(id);

        return "Expense Deleted Successfully";
    }
}