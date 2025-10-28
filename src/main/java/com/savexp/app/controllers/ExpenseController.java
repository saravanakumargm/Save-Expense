package com.savexp.app.controllers;

import com.savexp.app.common.ApiResponse;
import com.savexp.app.models.Expense;
import com.savexp.app.services.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping("/v1/expenses")
    public ResponseEntity<ApiResponse> createExpense(Expense expense){
        ApiResponse apiResponse = new ApiResponse();
        try{
            String result = expenseService.createExpense(expense);
             apiResponse.setMesssage("Success");
             apiResponse.setSuccess(true);
             apiResponse.setData(result);
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        }catch(Exception e){
            System.out.println(e.getMessage());
            apiResponse.setMesssage("Fail");
            apiResponse.setSuccess(false);
            apiResponse.setData(e.getMessage());
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }
    }
}
