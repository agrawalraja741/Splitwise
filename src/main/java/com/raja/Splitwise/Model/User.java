package com.raja.Splitwise.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity(name="SplitWiseUser")
public class User extends BaseEntity{

    private String name;
    private String email;
    private String password;

    @ManyToMany
    private List<UserExpense> userExpenses;

    @ManyToMany
    private List<Group> groups;

}
