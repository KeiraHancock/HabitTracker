package com.keira.habits.service;

import com.keira.habits.model.Habit;
import com.keira.habits.repository.HabitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitService {

    private final HabitRepository repo;

    public HabitService(HabitRepository repo) {
        this.repo = repo;
    }

    public List<Habit> findAll() {
        return repo.findAll();
    }

    public Habit findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Habit not found with id " + id));
    }

    public Habit create(Habit habit) {
        habit.setCompleted(habit.isCompleted()); // no-op, but explicit
        return repo.save(habit);
    }

    public Habit update(Long id, Habit updates) {
        Habit existing = findById(id);
        if (updates.getTitle() != null) existing.setTitle(updates.getTitle());
        if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
        existing.setCompleted(updates.isCompleted());
        return repo.save(existing);
    }

    public void delete(Long id) {
        Habit existing = findById(id);
        repo.delete(existing);
    }
}
