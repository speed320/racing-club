package ru.speed320.racing_club.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VehicleRequestDto {
    @NotBlank(message = "Type is required")
    private String type;
    @NotBlank(message = "Make is required")
    private String make;
    @NotBlank(message = "Model is required")
    private String model;
    @NotNull(message = "Year is required")
    private Integer year;
    @NotBlank(message = "Engine number is required")
    private String engineNumber;
    @NotNull(message = "Racer id is required")
    private Long racerId;

    private String description;
}
