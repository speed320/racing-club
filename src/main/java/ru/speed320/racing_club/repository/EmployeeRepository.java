package ru.speed320.racing_club.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.speed320.racing_club.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
