package com.example.demo.controller;

import com.example.demo.model.StrengthWorkout;
import com.example.demo.repository.StrengthWorkoutRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/strength")
public class StrengthWorkoutController {

    private final StrengthWorkoutRepository repository;

    public StrengthWorkoutController(StrengthWorkoutRepository repository) {
        this.repository = repository;
    }

    // GET — получить все силовые тренировки
    @GetMapping
    public List<StrengthWorkout> getAll() {
        System.out.println("Запрос GET /api/strength → возвращаем все записи");
        return repository.findAll();
    }

    // POST — создать новую силовую тренировку
    @PostMapping
    public ResponseEntity<?> create(@RequestBody StrengthWorkout workout) {
        System.out.println("=== ПОЛУЧЕН POST /api/strength ===");
        System.out.println("Объект: " + workout);
        System.out.println("  name:        " + workout.getName());
        System.out.println("  difficulty:  " + workout.getDifficulty());
        System.out.println("  durationMin: " + workout.getDurationMin());
        System.out.println("  setsCount:   " + workout.getSetsCount());

        try {
            StrengthWorkout saved = repository.save(workout);
            System.out.println("Успешно сохранено, id = " + saved.getId());
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            System.err.println("ОШИБКА ПРИ СОХРАНЕНИИ СИЛОВОЙ ТРЕНИРОВКИ:");
            e.printStackTrace();
            return ResponseEntity
                    .badRequest()
                    .body("Ошибка сервера: " + e.getMessage());
        }
    }

    // PUT — обновить существующую тренировку по id
    @PutMapping("/{id}")
    public ResponseEntity<StrengthWorkout> update(
            @PathVariable Integer id,
            @RequestBody StrengthWorkout updated) {

        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setDifficulty(updated.getDifficulty());
                    existing.setDurationMin(updated.getDurationMin());
                    existing.setSetsCount(updated.getSetsCount());

                    StrengthWorkout saved = repository.save(existing);
                    System.out.println("Обновлена тренировка id=" + id);
                    return ResponseEntity.ok(saved);
                })
                .orElseGet(() -> {
                    System.out.println("Не найдена тренировка для обновления: id=" + id);
                    return ResponseEntity.notFound().build();
                });
    }

    // DELETE — удалить по id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            System.out.println("Удалена тренировка id=" + id);
            return ResponseEntity.noContent().build();
        } else {
            System.out.println("Не найдена тренировка для удаления: id=" + id);
            return ResponseEntity.notFound().build();
        }
    }

    // GET по id — получить одну тренировку
    @GetMapping("/{id}")
    public ResponseEntity<StrengthWorkout> getById(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}