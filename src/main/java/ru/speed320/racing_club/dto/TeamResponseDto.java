package ru.speed320.racing_club.dto;

import lombok.Data;

import java.util.List;

@Data
public class TeamResponseDto {
    private Long id;
    private String name;
    private String city;
    private String contactInfo;
    private String managerName;
    private List<Long> racerIds;
}
