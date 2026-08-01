package com.example.expense_tracker.controller;

import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping
    public String addExpense(@RequestBody Expense expense) {
        expenseService.addExpense(expense);
        return "Expense Added Successfully!";
    }

    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }
    @GetMapping("/category/{category}")
public List<Expense> getExpensesByCategory(@PathVariable String category) {
    return expenseService.getExpensesByCategory(category);
}
@GetMapping("/total")
public double getTotalExpenses() {
    return expenseService.getTotalExpenses();
}
@PutMapping("/{id}")
public String updateExpense(@PathVariable int id,
                            @RequestBody Expense expense) {

    return expenseService.updateExpense(id, expense);
}
@DeleteMapping("/{id}")
public String deleteExpense(@PathVariable int id) {
    return expenseService.deleteExpense(id);
}
@GetMapping("/total/{category}")
public double getTotalByCategory(@PathVariable String category) {
    return expenseService.getTotalByCategory(category);
}
}