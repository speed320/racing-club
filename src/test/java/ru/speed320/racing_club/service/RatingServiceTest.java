package ru.speed320.racing_club.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.speed320.racing_club.model.Rating;
import ru.speed320.racing_club.model.RatingId;
import ru.speed320.racing_club.repository.RatingRepository;

import java.time.LocalTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RatingServiceTest {

    @Mock
    private RatingRepository repo;

    @InjectMocks
    private RatingService service;

    @Test
    void get_by_composite_id_ok() {
        RatingId id = new RatingId();
        id.setRacerId(1L);
        id.setRaceId(2L);

        Rating r = new Rating();
        r.setId(id);
        r.setRacerPlace(1);
        r.setRacerTime(LocalTime.of(1, 30));

        when(repo.findById(id)).thenReturn(Optional.of(r));

        var out = service.get(id);
        assertThat(out.getRacerPlace()).isEqualTo(1);
        verify(repo).findById(id);
    }

    @Test
    void update_changes_place_and_time() {
        RatingId id = new RatingId(); id.setRacerId(5L); id.setRaceId(6L);

        Rating existing = new Rating();
        existing.setId(id);
        existing.setRacerPlace(5);
        existing.setRacerTime(LocalTime.of(1, 40));

        when(repo.findById(id)).thenReturn(Optional.of(existing));

        Rating patch = new Rating();
        patch.setRacerPlace(2);
        patch.setRacerTime(LocalTime.of(1, 35));

        var out = service.update(5L, 6L, patch);

        assertThat(out.getRacerPlace()).isEqualTo(2);
        assertThat(out.getRacerTime()).isEqualTo(LocalTime.of(1, 35));
        verify(repo).findById(id);
        verifyNoMoreInteractions(repo);
    }

    @Test
    void delete_by_composite_id_ok() {
        service.delete(7L, 8L);
        verify(repo).deleteById(argThat(captured ->
                captured != null &&
                        Long.valueOf(7L).equals(captured.getRacerId()) &&
                        Long.valueOf(8L).equals(captured.getRaceId())
        ));
    }
}


