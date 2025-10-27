package com.savexp.app.services;

import com.savexp.app.models.Expense;
import com.savexp.app.respository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class ExpenseService {
    @Autowired
    private ExpenseRepository expenseRepository;
    public String createExpense(Expense expense) {
        expenseRepository.save(expense);
        return "Successfully Saved Expense";
    }
}
