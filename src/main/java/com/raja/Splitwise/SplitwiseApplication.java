package com.raja.Splitwise;

import com.raja.Splitwise.Controller.UserController;
import com.raja.Splitwise.DTO.UserRequestDTO;
import com.raja.Splitwise.DTO.UserResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SplitwiseApplication implements CommandLineRunner {

	@Autowired
	UserController userController;

	public static void main(String[] args) {
		SpringApplication.run(SplitwiseApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception
	{
		System.out.println("Welcome to Splitwise Application");

		UserRequestDTO userRequestDTO = new UserRequestDTO();
		userRequestDTO.setEmail("raja@gmail.com");
		userRequestDTO.setName("Raja");
		userRequestDTO.setPassword("password");
		UserResponseDTO userResponseDTO =  userController.createUser(userRequestDTO);

		if(userResponseDTO != null && userResponseDTO.getResponseCode() == 201) {
			System.out.println("User created successfully"+ userResponseDTO);
		}
		else {
			System.out.println(userResponseDTO.getResponseMessage());
		}
	}

}
