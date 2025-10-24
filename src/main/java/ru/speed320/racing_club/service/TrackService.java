package ru.speed320.racing_club.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.speed320.racing_club.model.Race;
import ru.speed320.racing_club.model.Track;
import ru.speed320.racing_club.repository.RaceRepository;
import ru.speed320.racing_club.repository.TrackRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class TrackService {
    private final TrackRepository tracks;
    private final RaceRepository races;

    @Transactional(readOnly = true)
    public List<Track> list() { return tracks.findAll(); }

    @Transactional(readOnly = true)
    public Track get(Long id) {
        return tracks.findById(id).orElseThrow(() -> new EntityNotFoundException("Track " + id + " not found"));
    }

    public Track create(Track body) {
        return tracks.save(body);
    }

    public Track update(Long id, Track patch) {
        Track e = get(id);
        e.setName(patch.getName());
        e.setLength(patch.getLength());
        e.setTurnsCount(patch.getTurnsCount());
        e.setSurfaceType(patch.getSurfaceType());
        e.setCountry(patch.getCountry());
        e.setCity(patch.getCity());
        e.setDescription(patch.getDescription());

        if (patch.getRaces() != null) {
            Set<Race> newSet = new HashSet<>();
            for (Race r : patch.getRaces()) {
                if (r.getId() == null) throw new EntityNotFoundException("Race id is required in Track.races");
                newSet.add(races.findById(r.getId())
                        .orElseThrow(() -> new EntityNotFoundException("Race " + r.getId() + " not found")));
            }
            e.setRaces(newSet);
        }
        return e;
    }

    public void delete(Long id) { tracks.deleteById(id); }
}

