package com.raja.Splitwise.Service;

import com.raja.Splitwise.Model.User;
import com.raja.Splitwise.Repository.UserRepository;
import org.aspectj.apache.bcel.classfile.Module;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public int createUser(String name,String email, String password) {

        if(name == null || email == null || password == null) {
            throw new IllegalArgumentException("Name and email are required");
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        Optional<User> alreadyPresent = userRepository.findByEmail(email);

        if(alreadyPresent.isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }

        User createdUser = userRepository.save(user);
        if(createdUser != null)
        {
            System.out.println("User created successfully"+ createdUser);
            return createdUser.getId();
        }

        return -1;
    }
}
