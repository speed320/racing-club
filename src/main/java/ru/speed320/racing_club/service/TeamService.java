package ru.speed320.racing_club.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.speed320.racing_club.model.Team;
import ru.speed320.racing_club.repository.TeamRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TeamService {
    private final TeamRepository teams;

    @Transactional()
    public List<Team> list() { return teams.findAll(); }

    @Transactional()
    public Team get(Long id) {
        return teams.findById(id).orElseThrow(() -> new EntityNotFoundException("Team " + id + " not found"));
    }

    public Team create(Team body) {
        return teams.save(body);
    }

    public Team update(Long id, Team patch) {
        Team e = get(id);
        e.setName(patch.getName());
        e.setCity(patch.getCity());
        e.setManagerName(patch.getManagerName());
        e.setContactInfo(patch.getContactInfo());
        return e; // JPA dirty checking
    }

    public void delete(Long id) { teams.deleteById(id); }
}
