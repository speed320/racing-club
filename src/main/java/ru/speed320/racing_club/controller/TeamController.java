package ru.speed320.racing_club.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.speed320.racing_club.model.Team;
import ru.speed320.racing_club.service.TeamService;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
@RequiredArgsConstructor
public class TeamController {
    private final TeamService service;

    @GetMapping
    public List<Team> list() { return service.list(); }

    @GetMapping("/{id}")
    public Team get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Team create(@RequestBody Team body) { return service.create(body); }

    @PutMapping("/{id}")
    public Team update(@PathVariable Long id, @RequestBody Team body) { return service.update(id, body); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
