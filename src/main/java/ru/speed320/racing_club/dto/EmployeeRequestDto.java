package ru.speed320.racing_club.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Past;
import lombok.Data;
import ru.speed320.racing_club.model.Gender;

import java.time.LocalDate;

@Data
public class EmployeeRequestDto {
    @NotBlank(message = "Full name cannot be blank")
    private String fullName;
    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;
    @NotBlank(message = "Passport cannot be blank")
    private String passport;
    @NotNull(message = "Gender is required")
    private Gender gender;
    private String placeOfLiving;
    @NotBlank(message = "Position is required")
    private String position;
}
