package ru.speed320.racing_club.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.speed320.racing_club.model.Track;
import ru.speed320.racing_club.service.TrackService;

import java.util.List;

@RestController
@RequestMapping("/api/tracks")
@RequiredArgsConstructor
public class TrackController {
    private final TrackService service;

    @GetMapping
    public List<Track> list() { return service.list(); }

    @GetMapping("/{id}")
    public Track get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Track create(@RequestBody Track body) { return service.create(body); }

    @PutMapping("/{id}")
    public Track update(@PathVariable Long id, @RequestBody Track body) { return service.update(id, body); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}

