package ru.speed320.racing_club.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.speed320.racing_club.model.Rating;
import ru.speed320.racing_club.model.RatingId;
import ru.speed320.racing_club.service.RatingService;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {
    private final RatingService service;

    @GetMapping
    public List<Rating> list() { return service.list(); }

    @GetMapping("/racer/{racerId}/race/{raceId}")
    public Rating get(@PathVariable Long racerId, @PathVariable Long raceId) {
        RatingId id = new RatingId(); id.setRacerId(racerId); id.setRaceId(raceId);
        return service.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Rating create(@RequestBody Rating body) { return service.create(body); }

    @PutMapping("/racer/{racerId}/race/{raceId}")
    public Rating update(@PathVariable Long racerId, @PathVariable Long raceId, @RequestBody Rating body) {
        return service.update(racerId, raceId, body);
    }

    @DeleteMapping("/racer/{racerId}/race/{raceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long racerId, @PathVariable Long raceId) {
        service.delete(racerId, raceId);
    }
}

