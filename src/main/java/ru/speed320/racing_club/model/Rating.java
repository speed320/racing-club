package ru.speed320.racing_club.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
@Entity
@NoArgsConstructor
@Table(name = "rating")
public class Rating {
    @EmbeddedId
    private RatingId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("racerId")
    @JoinColumn(name = "racer_id", nullable = false)
    private Racer racer;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("raceId")
    @JoinColumn(name = "race_id", nullable = false)
    private Race race;

    @Column(name = "racer_place", nullable = false)
    private Integer racerPlace;

    @Column(name = "racer_time", nullable = false)
    private LocalTime racerTime;

    @PrePersist @PreUpdate
    private void syncId() {
        if (id == null) id = new RatingId();
        id.setRacerId(racer != null ? racer.getId() : null);
        id.setRaceId(race  != null ? race.getId()  : null);
    }
}
