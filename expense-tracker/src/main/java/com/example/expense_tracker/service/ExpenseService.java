package com.example.expense_tracker.service;

import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    public void addExpense(Expense expense) {
        expenseRepository.save(expense);
    }

    public List<Expense> getExpensesByCategory(String category) {
        return expenseRepository.findByCategoryIgnoreCase(category);
    }

    public double getTotalExpenses() {
        return expenseRepository.findAll()
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }
    public String updateExpense(int id, Expense updatedExpense) {

    Expense expense = expenseRepository.findById(id).orElse(null);

    if (expense == null) {
        return "Expense Not Found";
    }

    expense.setTitle(updatedExpense.getTitle());
    expense.setAmount(updatedExpense.getAmount());
    expense.setCategory(updatedExpense.getCategory());
    expense.setDate(updatedExpense.getDate());

    expenseRepository.save(expense);

    return "Expense Updated Successfully";
}
// Delete Expense
public String deleteExpense(int id) {

    if (!expenseRepository.existsById(id)) {
        return "Expense Not Found";
    }

    expenseRepository.deleteById(id);

    return "Expense Deleted Successfully";
}
public double getTotalByCategory(String category) {

    return expenseRepository.findByCategoryIgnoreCase(category)
            .stream()
            .mapToDouble(Expense::getAmount)
            .sum();
}
}