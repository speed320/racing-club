package ru.speed320.racing_club.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.speed320.racing_club.model.Race;
import ru.speed320.racing_club.model.Racer;
import ru.speed320.racing_club.model.Rating;
import ru.speed320.racing_club.model.RatingId;
import ru.speed320.racing_club.repository.RaceRepository;
import ru.speed320.racing_club.repository.RacerRepository;
import ru.speed320.racing_club.repository.RatingRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RatingService {
    private final RatingRepository ratings;
    private final RacerRepository racers;
    private final RaceRepository races;

    @Transactional(readOnly = true)
    public List<Rating> list() { return ratings.findAll(); }

    @Transactional(readOnly = true)
    public Rating get(RatingId id) {
        return ratings.findById(id).orElseThrow(() -> new EntityNotFoundException("Rating not found"));
    }

    public Rating create(Rating body) {
        if (body.getRacer() == null || body.getRacer().getId() == null)
            throw new EntityNotFoundException("racer.id is required");
        if (body.getRace() == null || body.getRace().getId() == null)
            throw new EntityNotFoundException("race.id is required");

        Racer r = racers.findById(body.getRacer().getId())
                .orElseThrow(() -> new EntityNotFoundException("Racer " + body.getRacer().getId() + " not found"));
        Race ra = races.findById(body.getRace().getId())
                .orElseThrow(() -> new EntityNotFoundException("Race " + body.getRace().getId() + " not found"));

        body.setRacer(r);
        body.setRace(ra);

        return ratings.save(body);
    }

    public Rating update(Long racerId, Long raceId, Rating patch) {
        RatingId id = new RatingId(racerId, raceId);
        Rating e = get(id);
        e.setRacerPlace(patch.getRacerPlace());
        e.setRacerTime(patch.getRacerTime());
        return e;
    }

    public void delete(Long racerId, Long raceId) {
        ratings.deleteById(new RatingId(racerId, raceId));
    }
}
