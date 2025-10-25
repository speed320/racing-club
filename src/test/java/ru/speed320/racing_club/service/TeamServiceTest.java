package ru.speed320.racing_club.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.speed320.racing_club.model.Team;
import ru.speed320.racing_club.repository.TeamRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TeamServiceTest {

    @Mock
    private TeamRepository repo;

    @InjectMocks
    private TeamService service;

    @Test
    void list_returns_all() {
        Team t1 = new Team(); t1.setId(1L); t1.setName("Ferrari");
        Team t2 = new Team(); t2.setId(2L); t2.setName("Red Bull");
        when(repo.findAll()).thenReturn(List.of(t1, t2));

        var out = service.list();
        assertThat(out).hasSize(2);
        assertThat(out.get(0).getName()).isEqualTo("Ferrari");
        verify(repo).findAll();
    }

    @Test
    void get_returns_by_id() {
        Team t = new Team(); t.setId(10L); t.setName("McLaren");
        when(repo.findById(10L)).thenReturn(Optional.of(t));

        var out = service.get(10L);
        assertThat(out.getName()).isEqualTo("McLaren");
        verify(repo).findById(10L);
    }

    @Test
    void create_saves_entity() {
        Team toSave = new Team(); toSave.setName("Aston Martin");
        Team saved  = new Team(); saved.setId(7L); saved.setName("Aston Martin");
        when(repo.save(any(Team.class))).thenReturn(saved);

        var out = service.create(toSave);
        assertThat(out.getId()).isEqualTo(7L);

        ArgumentCaptor<Team> captor = ArgumentCaptor.forClass(Team.class);
        verify(repo).save(captor.capture());
        assertThat(captor.getValue().getName()).isEqualTo("Aston Martin");
    }

    @Test
    void update_changes_fields() {
        Team existing = new Team(); existing.setId(5L); existing.setName("Old");
        when(repo.findById(5L)).thenReturn(Optional.of(existing));

        Team patch = new Team(); patch.setName("New");
        var out = service.update(5L, patch);

        assertThat(out.getName()).isEqualTo("New");
        verify(repo).findById(5L);
        verifyNoMoreInteractions(repo);
    }

    @Test
    void delete_calls_repository() {
        service.delete(3L);
        verify(repo).deleteById(3L);
    }
}

