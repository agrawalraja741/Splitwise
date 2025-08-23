package com.raja.Splitwise.Controller;

import com.raja.Splitwise.DTO.UserRequestDTO;
import com.raja.Splitwise.DTO.UserResponseDTO;
import com.raja.Splitwise.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {

    @Autowired
    UserService userService;

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        UserResponseDTO userResponseDTO = new UserResponseDTO();
        try
        {
            String name = userRequestDTO.getName();
            String email = userRequestDTO.getEmail();
            String password = userRequestDTO.getPassword();

            int userId = userService.createUser(name,email,password);

            userResponseDTO.setUserId(userId);
            userResponseDTO.setResponseCode(201);
            userResponseDTO.setResponseMessage("Success");

        }
        catch(Exception e)
        {
            userResponseDTO.setResponseCode(400);
            userResponseDTO.setResponseMessage(e.getMessage());
        }
        return userResponseDTO;
    }
}
