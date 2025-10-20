package ru.speed320.racing_club.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

@Data
public class RaceResponseDto {
    private Long id;
    private String name;
    private LocalDate date;
    private String location;
    private String type;
    private Double distance;
    private String description;
    private String place;
    private LocalTime time;
    private Set<Long> trackIds;
}
