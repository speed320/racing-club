package ru.speed320.racing_club.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.speed320.racing_club.model.Employee;
import ru.speed320.racing_club.repository.EmployeeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeService {
    private final EmployeeRepository employees;

    @Transactional(readOnly = true)
    public List<Employee> list() { return employees.findAll(); }

    @Transactional(readOnly = true)
    public Employee get(Long id) {
        return employees.findById(id).orElseThrow(() -> new EntityNotFoundException("Employee " + id + " not found"));
    }

    public Employee create(Employee body) { return employees.save(body); }

    public Employee update(Long id, Employee patch) {
        Employee e = get(id);
        e.setFullName(patch.getFullName());
        e.setDateOfBirth(patch.getDateOfBirth());
        e.setPassport(patch.getPassport());
        e.setGender(patch.getGender());
        e.setPlaceOfLiving(patch.getPlaceOfLiving());
        e.setPosition(patch.getPosition());
        return e;
    }

    public void delete(Long id) { employees.deleteById(id); }
}