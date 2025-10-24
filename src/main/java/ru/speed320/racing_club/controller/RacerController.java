package ru.speed320.racing_club.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.speed320.racing_club.model.Racer;
import ru.speed320.racing_club.service.RacerService;

import java.util.List;

@RestController
@RequestMapping("/api/racers")
@RequiredArgsConstructor
public class RacerController {
    private final RacerService service;

    @GetMapping
    public List<Racer> list() { return service.list(); }

    @GetMapping("/{id}")
    public Racer get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Racer create(@RequestBody Racer body) { return service.create(body); }

    @PutMapping("/{id}")
    public Racer update(@PathVariable Long id, @RequestBody Racer body) { return service.update(id, body); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
