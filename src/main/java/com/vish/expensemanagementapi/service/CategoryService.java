package com.vish.expensemanagementapi.service;

import com.vish.expensemanagementapi.exception.CategoryNotFoundException;
import com.vish.expensemanagementapi.model.Category;
import com.vish.expensemanagementapi.repository.CategoryRepo;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    private final CategoryRepo repo;

    public CategoryService(CategoryRepo repo){
        this.repo = repo;
    }

    public Category addCategory(Category category){
        return repo.save(category);
    }

    public Category getCategoryById(Integer id){
        Category category = repo.findById(id).orElse(null);
        if(category == null){
            throw new CategoryNotFoundException("Category with id:"+id+" not found");
        }
        return category;
    }



}
