package com.savexp.app.models;

import com.savexp.app.common.Category;
import com.savexp.app.common.PaymentMode;

import java.util.Date;

public class Expense {
    String expenseId;
    String userId;
    Double amount;
    Category Category;
    PaymentMode paymentMode;
    String description;
    Date date;
    Date createdAt;
    Date updatedAt;
}
