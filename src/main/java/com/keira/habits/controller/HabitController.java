package com.keira.habits.controller;

import com.keira.habits.model.Habit;
import com.keira.habits.service.HabitService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/habits")
public class HabitController {

    private final HabitService service;

    public HabitController(HabitService service) {
        this.service = service;
    }

    // GET all
    @GetMapping
    public List<Habit> getAll() {
        return service.findAll();
    }

    // GET by id
    @GetMapping("/{id}")
    public Habit getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    // POST create
    @PostMapping
    public ResponseEntity<Habit> create(@Valid @RequestBody Habit habit) {
        Habit saved = service.create(habit);
        return ResponseEntity.created(URI.create("/api/habits/" + saved.getId())).body(saved);
    }

    // PUT update
    @PutMapping("/{id}")
    public Habit update(@PathVariable Long id, @Valid @RequestBody Habit habit) {
        return service.update(id, habit);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
