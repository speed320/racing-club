package ru.speed320.racing_club.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

@Data
public class RaceRequestDto {
    @NotBlank(message = "Name can not be blank")
    private String name;
    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate date;

    private String location;
    @NotBlank(message = "Type is required")
    private String type;

    private Double distance;
    private String description;
    private String place;
    private LocalTime time;
    private Set<Long> trackIds;
}
