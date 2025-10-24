package ru.speed320.racing_club.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.speed320.racing_club.model.Racer;
import ru.speed320.racing_club.model.Team;
import ru.speed320.racing_club.model.Vehicle;
import ru.speed320.racing_club.repository.RacerRepository;
import ru.speed320.racing_club.repository.TeamRepository;
import ru.speed320.racing_club.repository.VehicleRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RacerService {
    private final RacerRepository racers;
    private final TeamRepository teams;
    private final VehicleRepository vehicles;

    @Transactional(readOnly = true)
    public List<Racer> list() { return racers.findAll(); }

    @Transactional(readOnly = true)
    public Racer get(Long id) {
        return racers.findById(id).orElseThrow(() -> new EntityNotFoundException("Racer " + id + " not found"));
    }

    public Racer create(Racer body) {
        resolveTeam(body);
        resolveVehicles(body);
        return racers.save(body);
    }

    public Racer update(Long id, Racer patch) {
        Racer e = get(id);
        e.setFullName(patch.getFullName());
        e.setDateOfBirth(patch.getDateOfBirth());
        e.setCategory(patch.getCategory());
        e.setLicenseNumber(patch.getLicenseNumber());
        e.setContactInfo(patch.getContactInfo());
        e.setCountry(patch.getCountry());
        e.setPhoto(patch.getPhoto());

        if (patch.getTeam() != null) {
            e.setTeam(resolveTeamRef(patch.getTeam()));
        } else {
            e.setTeam(null);
        }

        if (patch.getVehicles() != null) {
            e.getVehicles().clear();
            for (Vehicle v : patch.getVehicles()) {
                if (v.getId() != null) {
                    Vehicle persisted = vehicles.findById(v.getId())
                            .orElseThrow(() -> new EntityNotFoundException("Vehicle " + v.getId() + " not found"));
                    persisted.setRacer(e);
                    e.getVehicles().add(persisted);
                } else {
                    v.setRacer(e);
                    e.getVehicles().add(v);
                }
            }
        }
        return e;
    }

    public void delete(Long id) { racers.deleteById(id); }

    private void resolveTeam(Racer r) {
        if (r.getTeam() != null) {
            r.setTeam(resolveTeamRef(r.getTeam()));
        }
    }

    private Team resolveTeamRef(Team t) {
        Long teamId = t.getId();
        if (teamId == null) return null;
        return teams.findById(teamId).orElseThrow(() -> new EntityNotFoundException("Team " + teamId + " not found"));
    }

    private void resolveVehicles(Racer r) {
        if (r.getVehicles() == null) return;
        List<Vehicle> newList = new ArrayList<>();
        for (Vehicle v : r.getVehicles()) {
            if (v.getId() != null) {
                Vehicle persisted = vehicles.findById(v.getId())
                        .orElseThrow(() -> new EntityNotFoundException("Vehicle " + v.getId() + " not found"));
                persisted.setRacer(r);
                newList.add(persisted);
            } else {
                v.setRacer(r);
                newList.add(v);
            }
        }
        r.setVehicles(newList);
    }
}
