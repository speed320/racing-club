package ru.speed320.racing_club.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.speed320.racing_club.model.Racer;
import ru.speed320.racing_club.repository.RacerRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RacerServiceTest {

    @Mock
    private RacerRepository repo;

    @InjectMocks
    private RacerService service;

    @Test
    void get_ok() {
        Racer r = new Racer();
        r.setId(1L);
        r.setFullName("Max Verstappen");
        when(repo.findById(1L)).thenReturn(Optional.of(r));

        var out = service.get(1L);
        assertThat(out.getFullName()).isEqualTo("Max Verstappen");
        verify(repo).findById(1L);
    }

    @Test
    void create_ok() {
        Racer in = new Racer();
        in.setFullName("Lewis Hamilton");
        Racer saved = new Racer();
        saved.setId(44L);
        saved.setFullName("Lewis Hamilton");

        when(repo.save(any(Racer.class))).thenReturn(saved);

        var out = service.create(in);
        assertThat(out.getId()).isEqualTo(44L);
        verify(repo).save(any(Racer.class));
    }

    @Test
    void update_changes_name() {
        Racer existing = new Racer(); existing.setId(7L); existing.setFullName("Old");
        when(repo.findById(7L)).thenReturn(Optional.of(existing));

        Racer patch = new Racer(); patch.setFullName("New");

        var out = service.update(7L, patch);

        assertThat(out.getFullName()).isEqualTo("New");
        verify(repo).findById(7L);
        verifyNoMoreInteractions(repo);
    }

    @Test
    void delete_ok() {
        service.delete(9L);
        verify(repo).deleteById(9L);
    }
}

