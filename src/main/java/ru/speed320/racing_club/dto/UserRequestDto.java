package ru.speed320.racing_club.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequestDto {
    @NotBlank(message = "Name can not be blank")
    private String name ;
    @NotBlank(message = "Password is required")
    private String password;
    @NotBlank(message = "Role is required")
    private String role;
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    private Long racerId;
    private Long employeeId;
}
