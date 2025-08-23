package com.raja.Splitwise.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class Expense extends BaseEntity{

    private ExpenseType expenseType;
    private double amount;
    private String description;
    private ExpenseStatus expenseStatus;

    @OneToOne
    private User WhoPaid;
    @OneToOne
    private User WhoOwned;

}
