package ru.speed320.racing_club.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import ru.speed320.racing_club.dto.RacerRequestDto;
import ru.speed320.racing_club.dto.RacerResponseDto;
import ru.speed320.racing_club.model.Racer;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RacerMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "team", source = "teamId", qualifiedByName = "teamIdToTeam")
    @Mapping(target = "vehicles", ignore = true)
    Racer toEntity(RacerRequestDto racerRequestDto);

    @Mapping(target = "teamId", source = "team.id")
    @Mapping(target = "vehicleIds", source = "vehicles")
    RacerResponseDto toDto(Racer racer);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "vehicles", ignore = true)
    void updateEntity(RacerRequestDto racerRequestDto, @MappingTarget Racer racer);
}
