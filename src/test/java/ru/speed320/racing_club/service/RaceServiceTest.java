package ru.speed320.racing_club.service;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.speed320.racing_club.model.Race;
import ru.speed320.racing_club.repository.RaceRepository;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RaceServiceTest {

    @Mock
    private RaceRepository repo;

    @InjectMocks
    private RaceService service;

    @Test
    void get_ok() {
        Race race = new Race();
        race.setId(3L);
        race.setName("Monaco");
        race.setDate(LocalDate.of(2025, 5, 1));

        when(repo.findById(3L)).thenReturn(Optional.of(race));

        var out = service.get(3L);
        assertThat(out.getName()).isEqualTo("Monaco");
    }

    @Test
    void create_ok() {
        Race in = new Race();
        in.setName("Spa");
        Race saved = new Race();
        saved.setId(10L);
        saved.setName("Spa");

        when(repo.save(any(Race.class))).thenReturn(saved);

        var out = service.create(in);
        assertThat(out.getId()).isEqualTo(10L);
        verify(repo).save(any(Race.class));
    }

    @Test
    void update_changes_name_and_date() {
        Race existing = new Race(); existing.setId(8L); existing.setName("Old"); existing.setDate(LocalDate.of(2024,1,1));
        when(repo.findById(8L)).thenReturn(Optional.of(existing));

        Race patch = new Race(); patch.setName("New"); patch.setDate(LocalDate.of(2026,2,2));

        var out = service.update(8L, patch);

        assertThat(out.getName()).isEqualTo("New");
        assertThat(out.getDate()).isEqualTo(LocalDate.of(2026,2,2));
        verify(repo).findById(8L);
        verifyNoMoreInteractions(repo);
    }

    @Test
    void delete_ok() {
        service.delete(12L);
        verify(repo).deleteById(12L);
    }
}

