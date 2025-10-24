package ru.speed320.racing_club.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.speed320.racing_club.model.Racer;
import ru.speed320.racing_club.model.Vehicle;
import ru.speed320.racing_club.repository.RacerRepository;
import ru.speed320.racing_club.repository.VehicleRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleService {
    private final VehicleRepository vehicles;
    private final RacerRepository racers;

    @Transactional(readOnly = true)
    public List<Vehicle> list() { return vehicles.findAll(); }

    @Transactional(readOnly = true)
    public Vehicle get(Long id) {
        return vehicles.findById(id).orElseThrow(() -> new EntityNotFoundException("Vehicle " + id + " not found"));
    }

    public Vehicle create(Vehicle body) {
        resolveRacer(body);
        return vehicles.save(body);
    }

    public Vehicle update(Long id, Vehicle patch) {
        Vehicle e = get(id);
        e.setType(patch.getType());
        e.setModel(patch.getModel());
        e.setYear(patch.getYear());
        e.setEngineNumber(patch.getEngineNumber());
        e.setDescription(patch.getDescription());

        if (patch.getRacer() != null) {
            e.setRacer(resolveRacerRef(patch.getRacer()));
        } else {
            e.setRacer(null);
        }
        return e;
    }

    public void delete(Long id) { vehicles.deleteById(id); }

    private void resolveRacer(Vehicle v) {
        if (v.getRacer() != null) v.setRacer(resolveRacerRef(v.getRacer()));
    }

    private Racer resolveRacerRef(Racer r) {
        Long rid = r.getId();
        if (rid == null) throw new EntityNotFoundException("Vehicle requires racer.id");
        return racers.findById(rid).orElseThrow(() -> new EntityNotFoundException("Racer " + rid + " not found"));
    }
}
