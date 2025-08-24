package com.raja.Splitwise.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class UserExpense extends BaseEntity{

    private ExpenseType expenseType;
    private double amount;

    @OneToOne
    private User currentUser;

}
