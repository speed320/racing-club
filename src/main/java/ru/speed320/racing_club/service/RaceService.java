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
public class RaceService {
    private final RaceRepository races;
    private final TrackRepository tracks;

    @Transactional(readOnly = true)
    public List<Race> list() { return races.findAll(); }

    @Transactional(readOnly = true)
    public Race get(Long id) {
        return races.findById(id).orElseThrow(() -> new EntityNotFoundException("Race " + id + " not found"));
    }

    public Race create(Race body) {
        resolveTracks(body);
        return races.save(body);
    }

    public Race update(Long id, Race patch) {
        Race e = get(id);
        e.setName(patch.getName());
        e.setDate(patch.getDate());
        e.setLocation(patch.getLocation());
        e.setType(patch.getType());
        e.setDistance(patch.getDistance());
        e.setDescription(patch.getDescription());
        e.setPlace(patch.getPlace());
        e.setTime(patch.getTime());

        if (patch.getTracks() != null) {
            e.setTracks(resolveTracksRef(patch.getTracks()));
        }
        return e;
    }

    public void delete(Long id) { races.deleteById(id); }

    private void resolveTracks(Race r) {
        if (r.getTracks() == null || r.getTracks().isEmpty()) return;
        r.setTracks(resolveTracksRef(r.getTracks()));
    }

    private Set<Track> resolveTracksRef(Set<Track> in) {
        Set<Track> out = new HashSet<>();
        for (Track t : in) {
            if (t.getId() == null) throw new EntityNotFoundException("Track id is required in Race.tracks");
            out.add(tracks.findById(t.getId())
                    .orElseThrow(() -> new EntityNotFoundException("Track " + t.getId() + " not found")));
        }
        return out;
    }
}