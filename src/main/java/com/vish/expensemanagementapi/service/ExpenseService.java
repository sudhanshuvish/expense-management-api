package com.vish.expensemanagementapi.service;

import com.vish.expensemanagementapi.dto.ExpenseRequestDTO;
import com.vish.expensemanagementapi.dto.ExpenseResponseDTO;
import com.vish.expensemanagementapi.exception.ExpenseNotFoundException;
import com.vish.expensemanagementapi.model.Expense;
import com.vish.expensemanagementapi.repository.ExpenseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExpenseService {
    @Autowired
    ExpenseRepo repo;

    @Autowired
    CategoryService categoryService;

    public Expense addExpense(Expense expense){
        return repo.save(expense);
    }

    public Page<ExpenseResponseDTO> getAllExpenses(Pageable pageable) {
        Page<Expense> expenses = repo.findAll(pageable);
//        List<ExpenseResponseDTO> expenseResponseDTOList = new ArrayList<>();
//        for (Expense e : expenses) {
//            expenseResponseDTOList.add(new ExpenseResponseDTO(e.getCategory().getName(), e.getAmount(), e.getDate(), e.getDescription(), e.getId()));
//        }
//        return expenseResponseDTOList;
        return expenses.map(
                e-> new ExpenseResponseDTO(
                        e.getCategory().getName(),
                        e.getAmount(),
                        e.getDate(),
                        e.getDescription(),
                        e.getId()
                )
        );
    }
    public ExpenseResponseDTO getExpenseById(int id){

        Expense e =  repo.findById(id).orElse(null);
        if(e == null){
            throw new ExpenseNotFoundException("Expense with id: "+id+" not found");
        }

        return new ExpenseResponseDTO(e.getCategory().getName(), e.getAmount(), e.getDate(), e.getDescription(), e.getId());

    }
    public void deleteExpense(int id){
        repo.deleteById(id);
    }
    public ExpenseResponseDTO updateExpense(Integer id, ExpenseRequestDTO expenseRequestDTO){
        Expense expense = new Expense();
        expense.setCategory(categoryService.getCategoryById(expenseRequestDTO.getCategoryId()));
        expense.setDate(expenseRequestDTO.getDate());
        expense.setDescription(expenseRequestDTO.getDescription());
        expense.setAmount(expenseRequestDTO.getAmount());

        Expense existing = repo.findById(id).orElse(null);
        if(existing == null){
            return null;
        }
        existing.setAmount(expense.getAmount());
        existing.setDate(expense.getDate());
        existing.setCategory(expense.getCategory());
        existing.setDescription(expense.getDescription());

        repo.save(existing);

        return new ExpenseResponseDTO(existing.getCategory().getName(), existing.getAmount(), existing.getDate(), existing.getDescription(), existing.getId());

    }


}
