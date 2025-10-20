package ru.speed320.racing_club.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.Data;
import ru.speed320.racing_club.model.Gender;

import java.time.LocalDate;
import java.util.List;

@Data
public class RacerRequestDto {
    @NotBlank(message = "Name cannot be blank")
    private String fullName;
    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;
    @NotBlank(message = "Category is required")
    private String category;
    @NotBlank(message = "License number is required")
    private String licenseNumber;

    private String contactInfo;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotBlank(message = "Country is required")
    private String country;

    @NotNull(message = "Team id is required")
    private Long teamId;

    private String photo;
    private List<Long> vehicleIds;
}
