package ru.speed320.racing_club.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class TeamRequestDto {
    @NotBlank(message = "Name can not be blank")
    private String name;

    private String city;
    private String contactInfo;
    private String managerName;
    private List<Long> racerIds;
}
