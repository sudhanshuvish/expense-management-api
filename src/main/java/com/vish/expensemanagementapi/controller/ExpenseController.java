package com.vish.expensemanagementapi.controller;

import com.vish.expensemanagementapi.dto.ExpenseRequestDTO;
import com.vish.expensemanagementapi.dto.ExpenseResponseDTO;
import com.vish.expensemanagementapi.model.Expense;
import com.vish.expensemanagementapi.service.CategoryService;
import com.vish.expensemanagementapi.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service){
        this.service = service;
    }
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/expenses")
    public ResponseEntity<ExpenseResponseDTO> createExpense(@RequestBody @Valid ExpenseRequestDTO expenseRequestDTO){
        Expense expense = new Expense();
        expense.setDescription(expenseRequestDTO.getDescription());
        expense.setDate(expenseRequestDTO.getDate());
        expense.setAmount(expenseRequestDTO.getAmount());
        expense.setCategory(categoryService.getCategoryById(expenseRequestDTO.getCategoryId()));
        Expense savedExpense = service.addExpense(expense);

        ExpenseResponseDTO expenseResponseDTO = service.getExpenseById(savedExpense.getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(expenseResponseDTO);

    }

    @GetMapping("/expenses/{id}")
    public ResponseEntity<ExpenseResponseDTO> getExpenseById(@PathVariable int id){

        ExpenseResponseDTO expenseResponseDTO = service.getExpenseById(id);

        if(expenseResponseDTO == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(expenseResponseDTO);
    }

    @GetMapping("/expenses")
    public ResponseEntity<Page<ExpenseResponseDTO>> getExpenses(Pageable pageable){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAllExpenses(pageable));

    }

    @PutMapping("/expenses/{id}")
    public ResponseEntity<ExpenseResponseDTO> updateExpense(@PathVariable Integer id, @RequestBody @Valid ExpenseRequestDTO expenseRequestDTO){


        if(service.updateExpense(id, expenseRequestDTO)==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(service.updateExpense(id, expenseRequestDTO));
    }

    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable int id){
        if(service.getExpenseById(id)==null){
            return ResponseEntity.notFound().build();
        }
        service.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }

}
