package com.raja.Splitwise.DTO;

import lombok.Data;

@Data
public class UserResponseDTO {
    private int userId;
    private int responseCode;
    private String responseMessage;
}
