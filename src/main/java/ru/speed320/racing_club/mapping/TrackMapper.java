package ru.speed320.racing_club.mapping;

import org.mapstruct.*;
import ru.speed320.racing_club.dto.TrackRequestDto;
import ru.speed320.racing_club.dto.TrackResponseDto;
import ru.speed320.racing_club.model.Track;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TrackMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "races", ignore = true)
    Track toEntity(TrackRequestDto trackRequestDto);

    @Mapping(source = "races", target = "raceIds")
    TrackResponseDto toDto(Track track);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "races", ignore = true)
    void updateEntity(TrackRequestDto trackRequestDto, @MappingTarget Track track);
}
