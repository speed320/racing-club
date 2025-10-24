package ru.speed320.racing_club.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class RatingId implements Serializable {

    @Column(name = "racer_id", nullable = false)
    private Long racerId;

    @Column(name = "race_id", nullable = false)
    private Long raceId;
}
