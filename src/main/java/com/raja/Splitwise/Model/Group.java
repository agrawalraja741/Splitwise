package com.raja.Splitwise.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.util.List;

@Data
@Entity(name="SplitWiseGroup")
public class Group extends BaseEntity{

    private String name;
    private String description;

    @ManyToMany
    private List<User> members;

    @OneToOne
    private User adminUser;

    @OneToMany
    private List<Expense> expenses;
}
