package ru.speed320.racing_club.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.speed320.racing_club.model.Vehicle;
import ru.speed320.racing_club.repository.VehicleRepository;

import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {

    @Mock VehicleRepository repo;
    @InjectMocks VehicleService service;

    @Test
    void list_returns_all() {
        Vehicle v1 = new Vehicle(); v1.setId(1L); v1.setModel("GT-R");
        Vehicle v2 = new Vehicle(); v2.setId(2L); v2.setModel("Supra");
        when(repo.findAll()).thenReturn(List.of(v1, v2));

        var out = service.list();
        assertThat(out).hasSize(2);
        verify(repo).findAll();
    }

    @Test
    void get_ok() {
        Vehicle v = new Vehicle(); v.setId(10L); v.setModel("911");
        when(repo.findById(10L)).thenReturn(Optional.of(v));

        var out = service.get(10L);
        assertThat(out.getModel()).isEqualTo("911");
        verify(repo).findById(10L);
    }

    @Test
    void get_not_found_throws() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.get(99L))
                .isInstanceOf(EntityNotFoundException.class);
    }

    @Test
    void create_ok() {
        Vehicle in = new Vehicle(); in.setModel("Challenger");
        Vehicle saved = new Vehicle(); saved.setId(7L); saved.setModel("Challenger");
        when(repo.save(any(Vehicle.class))).thenReturn(saved);

        var out = service.create(in);
        assertThat(out.getId()).isEqualTo(7L);
        verify(repo).save(any(Vehicle.class));
    }

    @Test
    void update_changes_fields() {
        Vehicle existing = new Vehicle(); existing.setId(5L); existing.setModel("Old");
        when(repo.findById(5L)).thenReturn(Optional.of(existing));

        Vehicle patch = new Vehicle(); patch.setModel("New");
        var out = service.update(5L, patch);

        assertThat(out.getModel()).isEqualTo("New");
        verify(repo).findById(5L);
        verifyNoMoreInteractions(repo);
    }

    @Test
    void delete_ok() {
        service.delete(3L);
        verify(repo).deleteById(3L);
    }
}

