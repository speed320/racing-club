package ru.speed320.racing_club.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@NoArgsConstructor
@Table(name = "team")
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    private String city;

    @Column(name = "contact_info")
    private String contactInfo;

    @Column(name = "manager_name")
    private String managerName;

    @OneToMany(mappedBy = "team")
    private List<Racer> racers;
}
