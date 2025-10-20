package ru.speed320.racing_club.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import ru.speed320.racing_club.dto.RaceRequestDto;
import ru.speed320.racing_club.dto.RaceResponseDto;
import ru.speed320.racing_club.model.Race;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RaceMapper{
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "tracks", ignore = true)
    Race toEntity(RaceRequestDto raceRequestDto);

    @Mapping(source = "tracks", target = "trackIds")
    RaceResponseDto toDto(Race race);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "tracks", ignore = true)
    void updateEntity(RaceRequestDto raceRequestDto, @MappingTarget Race race);


}
