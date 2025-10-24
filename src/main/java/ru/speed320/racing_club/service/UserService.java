package ru.speed320.racing_club.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.speed320.racing_club.model.Employee;
import ru.speed320.racing_club.model.Racer;
import ru.speed320.racing_club.model.User;
import ru.speed320.racing_club.repository.EmployeeRepository;
import ru.speed320.racing_club.repository.RacerRepository;
import ru.speed320.racing_club.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepository users;
    private final RacerRepository racers;
    private final EmployeeRepository employees;

    @Transactional(readOnly = true)
    public List<User> list() { return users.findAll(); }

    @Transactional(readOnly = true)
    public User get(Long id) {
        return users.findById(id).orElseThrow(() -> new EntityNotFoundException("User " + id + " not found"));
    }

    public User create(User body) {
        resolveLinks(body);
        return users.save(body);
    }

    public User update(Long id, User patch) {
        User e = get(id);
        e.setEmail(patch.getEmail());
        if (patch.getPassword() != null) e.setPassword(patch.getPassword());
        e.setRole(patch.getRole());

        if (patch.getRacer() != null || patch.getEmployee() != null) {
            e.setRacer(resolveRacerRef(patch.getRacer()));
            e.setEmployee(resolveEmployeeRef(patch.getEmployee()));
        } else {
            e.setRacer(null);
            e.setEmployee(null);
        }
        return e;
    }

    public void delete(Long id) { users.deleteById(id); }

    private void resolveLinks(User u) {
        u.setRacer(resolveRacerRef(u.getRacer()));
        u.setEmployee(resolveEmployeeRef(u.getEmployee()));
    }

    private Racer resolveRacerRef(Racer r) {
        if (r == null) return null;
        if (r.getId() == null) throw new EntityNotFoundException("user.racer.id is required");
        return racers.findById(r.getId()).orElseThrow(() -> new EntityNotFoundException("Racer " + r.getId() + " not found"));
    }

    private Employee resolveEmployeeRef(Employee e) {
        if (e == null) return null;
        if (e.getId() == null) throw new EntityNotFoundException("user.employee.id is required");
        return employees.findById(e.getId()).orElseThrow(() -> new EntityNotFoundException("Employee " + e.getId() + " not found"));
    }
}

