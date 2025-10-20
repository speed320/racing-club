package ru.speed320.racing_club.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import ru.speed320.racing_club.dto.TeamRequestDto;
import ru.speed320.racing_club.dto.TeamResponseDto;
import ru.speed320.racing_club.model.Team;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TeamMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "racers", ignore = true)
    Team toEntity(TeamRequestDto teamRequestDto);

    @Mapping(source = "racers", target = "racerIds")
    TeamResponseDto toDto(Team team);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "racers", ignore = true)
    void updateEntity(TeamRequestDto teamRequestDto, @MappingTarget Team team);
}
