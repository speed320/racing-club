package ru.speed320.racing_club.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.speed320.racing_club.model.AppUser;
import ru.speed320.racing_club.model.Role;
import ru.speed320.racing_club.repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock UserRepository repo;
    @InjectMocks UserService service;

    @Test
    void list_returns_all() {
        AppUser u1 = new AppUser(); u1.setId(1L); u1.setEmail("a@b.c"); u1.setRole(Role.Racer);
        AppUser u2 = new AppUser(); u2.setId(2L); u2.setEmail("c@d.e"); u2.setRole(Role.Admin);
        when(repo.findAll()).thenReturn(List.of(u1, u2));

        var out = service.list();
        assertThat(out).hasSize(2);
        verify(repo).findAll();
    }

    @Test
    void get_ok() {
        AppUser u = new AppUser(); u.setId(10L); u.setEmail("admin@racingclub.com"); u.setRole(Role.Admin);
        when(repo.findById(10L)).thenReturn(Optional.of(u));

        var out = service.get(10L);
        assertThat(out.getEmail()).isEqualTo("admin@racingclub.com");
        verify(repo).findById(10L);
    }

    @Test
    void get_not_found_throws() {
        when(repo.findById(404L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.get(404L))
                .isInstanceOf(EntityNotFoundException.class);
    }

    @Test
    void create_ok() {
        AppUser in = new AppUser(); in.setEmail("new@rc.com"); in.setRole(Role.Racer); in.setPassword("$2a$...");
        AppUser saved = new AppUser(); saved.setId(7L); saved.setEmail("new@rc.com"); saved.setRole(Role.Racer);
        when(repo.save(any(AppUser.class))).thenReturn(saved);

        var out = service.create(in);
        assertThat(out.getId()).isEqualTo(7L);
        verify(repo).save(any(AppUser.class));
    }

    @Test
    void update_changes_email_and_role() {
        AppUser existing = new AppUser(); existing.setId(5L); existing.setEmail("old@rc.com"); existing.setRole(Role.Racer);
        when(repo.findById(5L)).thenReturn(Optional.of(existing));

        AppUser patch = new AppUser(); patch.setEmail("new@rc.com"); patch.setRole(Role.Admin);
        var out = service.update(5L, patch);

        assertThat(out.getEmail()).isEqualTo("new@rc.com");
        assertThat(out.getRole()).isEqualTo(Role.Admin);
        verify(repo).findById(5L);
        verifyNoMoreInteractions(repo);
    }

    @Test
    void delete_ok() {
        service.delete(3L);
        verify(repo).deleteById(3L);
    }
}

