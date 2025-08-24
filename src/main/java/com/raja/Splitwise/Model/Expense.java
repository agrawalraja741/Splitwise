package com.raja.Splitwise.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Expense extends BaseEntity{

    private ExpenseType expenseType;
    private double amount;
    private String description;
    private ExpenseStatus expenseStatus;

    @OneToMany
    private List<UserExpense> paidBy;
    @OneToMany
    private List<UserExpense> paidFor;

}
