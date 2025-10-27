package com.savexp.app.respository;

import com.savexp.app.models.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense,String> {
}

