package ru.speed320.racing_club.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Entity
@NoArgsConstructor
@Table(name = "track")
public class Track {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Double length;

    @Column(name = "turns_count")
    private Integer turnsCount;

    @Column(name = "surface_type")
    private String surfaceType;

    private String description;
    private String country;
    private String city;

    @ManyToMany(mappedBy = "tracks")
    private Set<Race> races;
}
