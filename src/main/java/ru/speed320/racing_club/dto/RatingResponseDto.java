package ru.speed320.racing_club.dto;

import lombok.Data;

import java.time.LocalTime;

@Data
public class RatingResponseDto {
    private Long racerId;
    private Long raceId;
    private Integer racerPlace;
    private LocalTime racerTime;
}
