package ru.speed320.racing_club.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.speed320.racing_club.model.Track;
import ru.speed320.racing_club.repository.TrackRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TrackServiceTest {

    @Mock
    private TrackRepository repo;

    @InjectMocks
    private TrackService service;

    @Test
    void get_ok() {
        Track t = new Track();
        t.setId(1L);
        t.setName("Monza");

        when(repo.findById(1L)).thenReturn(Optional.of(t));

        var out = service.get(1L);
        assertThat(out.getName()).isEqualTo("Monza");
    }

    @Test
    void create_ok() {
        Track in = new Track();
        in.setName("Imola");
        Track saved = new Track();
        saved.setId(2L);
        saved.setName("Imola");

        when(repo.save(any(Track.class))).thenReturn(saved);

        var out = service.create(in);
        assertThat(out.getId()).isEqualTo(2L);
        verify(repo).save(any(Track.class));
    }

    @Test
    void update_changes_name() {
        Track existing = new Track(); existing.setId(3L); existing.setName("Old");
        when(repo.findById(3L)).thenReturn(Optional.of(existing));

        Track patch = new Track(); patch.setName("New");

        var out = service.update(3L, patch);

        assertThat(out.getName()).isEqualTo("New");
        verify(repo).findById(3L);
        verifyNoMoreInteractions(repo);
    }

    @Test
    void delete_ok() {
        service.delete(4L);
        verify(repo).deleteById(4L);
    }
}
