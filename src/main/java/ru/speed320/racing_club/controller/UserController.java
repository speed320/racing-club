package ru.speed320.racing_club.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.speed320.racing_club.model.AppUser;
import ru.speed320.racing_club.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;

    @GetMapping
    public List<AppUser> list() { return service.list(); }

    @GetMapping("/{id}")
    public AppUser get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppUser create(@RequestBody AppUser body) { return service.create(body); }

    @PutMapping("/{id}")
    public AppUser update(@PathVariable Long id, @RequestBody AppUser body) { return service.update(id, body); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}