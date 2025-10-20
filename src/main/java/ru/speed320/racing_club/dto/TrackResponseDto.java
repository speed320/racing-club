package ru.speed320.racing_club.dto;

import lombok.Data;

import java.util.Set;

@Data
public class TrackResponseDto {
    private Long id;
    private String name;
    private Double length;
    private Integer turnsCount;
    private String surfaceType;
    private String description;
    private String country;
    private String city;
    private Set<Long> raceIds;
}
