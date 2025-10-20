package ru.speed320.racing_club.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Set;

@Data
public class TrackRequestDto {
    @NotBlank(message = "Name can not be blank")
    private String name;

    private Double length;
    private Integer turnsCount;
    private String surfaceType;
    private String description;
    private String country;
    private String city;
    private Set<Long> raceIds;
}
