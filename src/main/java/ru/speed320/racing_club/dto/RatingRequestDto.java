package ru.speed320.racing_club.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.Data;

import java.time.LocalTime;

@Data
public class RatingRequestDto {
    @NotNull(message = "Racer id is required")
    private Long racerId;
    @NotNull(message = "Race id is required")
    private Long raceId;
    @NotNull(message = "Racer place is required")
    private Integer racerPlace;
    @NotNull(message = "Racer time is required")
    @Past(message = "Racer time must be in the past")
    private LocalTime racerTime;
}
