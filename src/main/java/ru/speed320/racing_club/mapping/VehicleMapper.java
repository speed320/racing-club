package ru.speed320.racing_club.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import ru.speed320.racing_club.dto.VehicleRequestDto;
import ru.speed320.racing_club.dto.VehicleResponseDto;
import ru.speed320.racing_club.model.Vehicle;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface VehicleMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "racer", ignore = true)
    Vehicle toEntity(VehicleRequestDto vehicleRequestDto);

    @Mapping(source = "racer", target = "racerId")
    VehicleResponseDto toDto(Vehicle vehicle);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "racer", ignore = true)
    void updateEntity(VehicleRequestDto vehicleRequestDto, @MappingTarget Vehicle vehicle);

}
