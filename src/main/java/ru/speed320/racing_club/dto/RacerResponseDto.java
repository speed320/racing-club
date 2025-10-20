package ru.speed320.racing_club.dto;

import lombok.Data;
import ru.speed320.racing_club.model.Gender;

import java.time.LocalDate;
import java.util.List;

@Data
public class RacerResponseDto {
    private Long id;
    private String fullName;
    private LocalDate dateOfBirth;
    private String category;
    private String licenseNumber;
    private String contactInfo;
    private Gender gender;
    private String country;
    private Long teamId;
    private String photo;
    private List<Long> vehicleIds;
}
