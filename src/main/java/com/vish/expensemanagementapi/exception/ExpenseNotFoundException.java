package com.vish.expensemanagementapi.exception;

public class ExpenseNotFoundException extends RuntimeException{

    public ExpenseNotFoundException(String s){
            super(s);
    }
}
