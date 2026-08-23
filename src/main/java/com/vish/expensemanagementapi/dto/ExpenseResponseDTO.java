package com.vish.expensemanagementapi.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ExpenseResponseDTO {

    private Integer id;
    private String description;
    private BigDecimal amount;
    private LocalDate date;
    private String categoryName;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public ExpenseResponseDTO(String categoryName, BigDecimal amount, LocalDate date, String description, Integer id) {
        this.categoryName = categoryName;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.id = id;
    }
}
