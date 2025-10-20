package ru.speed320.racing_club.dto;

import lombok.Data;

@Data
public class VehicleResponseDto {
    private Long id;
    private String type;
    private String make;
    private String model;
    private Integer year;
    private String engineNumber;
    private Long racerId;
    private String description;
}
