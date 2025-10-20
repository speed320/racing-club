package ru.speed320.racing_club.dto;

import lombok.Data;

@Data
public class UserResponseDto {
    private Long id;
    private String name;
    private String role;
    private String email;
    private Long racerId;
    private Long employeeId;
}
