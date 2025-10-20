package ru.speed320.racing_club.dto;

import lombok.Data;
import ru.speed320.racing_club.model.Gender;

import java.time.LocalDate;

@Data
public class EmployeeResponseDto {
    private Long id;
    private String fullName;
    private LocalDate dateOfBirth;
    private String passport;
    private Gender gender;
    private String placeOfLiving;
    private String position;
}
