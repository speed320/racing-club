package ru.speed320.racing_club.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.speed320.racing_club.model.Employee;
import ru.speed320.racing_club.repository.EmployeeRepository;

import jakarta.persistence.EntityNotFoundException;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock EmployeeRepository repo;
    @InjectMocks EmployeeService service;

    @Test
    void get_ok() {
        Employee e = new Employee(); e.setId(1L); e.setFullName("John Doe");
        when(repo.findById(1L)).thenReturn(Optional.of(e));

        var out = service.get(1L);
        assertThat(out.getFullName()).isEqualTo("John Doe");
        verify(repo).findById(1L);
    }

    @Test
    void get_not_found_throws() {
        when(repo.findById(77L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.get(77L))
                .isInstanceOf(EntityNotFoundException.class);
    }

    @Test
    void create_ok() {
        Employee in = new Employee(); in.setFullName("Alice");
        Employee saved = new Employee(); saved.setId(9L); saved.setFullName("Alice");
        when(repo.save(any(Employee.class))).thenReturn(saved);

        var out = service.create(in);
        assertThat(out.getId()).isEqualTo(9L);
        verify(repo).save(any(Employee.class));
    }

    @Test
    void update_changes_name() {
        Employee existing = new Employee(); existing.setId(5L); existing.setFullName("Old");
        when(repo.findById(5L)).thenReturn(Optional.of(existing));

        Employee patch = new Employee(); patch.setFullName("New");
        var out = service.update(5L, patch);

        assertThat(out.getFullName()).isEqualTo("New");
        verify(repo).findById(5L);
        verifyNoMoreInteractions(repo);
    }

    @Test
    void delete_ok() {
        service.delete(4L);
        verify(repo).deleteById(4L);
    }
}

