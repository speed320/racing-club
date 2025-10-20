package ru.speed320.racing_club.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import ru.speed320.racing_club.dto.EmployeeRequestDto;
import ru.speed320.racing_club.dto.EmployeeResponseDto;
import ru.speed320.racing_club.model.Employee;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EmployeeMapper {
    @Mapping(target = "id", ignore = true)
    Employee toEntity (EmployeeRequestDto employeeRequestDto);

    EmployeeResponseDto toDto (Employee employee);

    @Mapping(target = "id", ignore = true)
    void updateEntity (EmployeeRequestDto employeeRequestDto, @MappingTarget Employee employee);
}
