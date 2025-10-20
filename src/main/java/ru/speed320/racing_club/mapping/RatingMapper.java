package ru.speed320.racing_club.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.speed320.racing_club.dto.RatingRequestDto;
import ru.speed320.racing_club.model.Rating;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RatingMapper {
    @Mapping(source = "racerId", target = "racer.id")
    @Mapping(source = "raceId", target = "race.id")
    @Mapping(source = "racerId", target = "racer")
    @Mapping(source = "raceId", target = "race")
    Rating toEntity(RatingRequestDto ratingRequestDto);
}
