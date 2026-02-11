package com.example.demo.controller;

import com.example.demo.model.CardioWorkout;
import com.example.demo.repository.CardioWorkoutRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cardio")
public class CardioWorkoutController {

    private final CardioWorkoutRepository repository;

    public CardioWorkoutController(CardioWorkoutRepository repository) {
        this.repository = repository;
    }

    // GET — получить все кардио тренировки
    @GetMapping
    public List<CardioWorkout> getAll() {
        System.out.println("Запрос GET /api/cardio → возвращаем все записи");
        return repository.findAll();
    }

    // POST — создать новую кардио тренировку
    @PostMapping
    public ResponseEntity<?> create(@RequestBody CardioWorkout workout) {
        System.out.println("=== ПОЛУЧЕН POST /api/cardio ===");
        System.out.println("Объект: " + workout);
        System.out.println("  name:        " + workout.getName());
        System.out.println("  difficulty:  " + workout.getDifficulty());
        System.out.println("  durationMin: " + workout.getDurationMin());
        System.out.println("  isOutdoor:   " + workout.isOutdoor());

        try {
            CardioWorkout saved = repository.save(workout);
            System.out.println("Успешно сохранено, id = " + saved.getId());
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            System.err.println("ОШИБКА ПРИ СОХРАНЕНИИ КАРДИО ТРЕНИРОВКИ:");
            e.printStackTrace();
            return ResponseEntity
                    .badRequest()
                    .body("Ошибка сервера: " + e.getMessage());
        }
    }

    // PUT — обновить существующую кардио тренировку по id
    @PutMapping("/{id}")
    public ResponseEntity<CardioWorkout> update(
            @PathVariable Integer id,
            @RequestBody CardioWorkout updated) {

        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setDifficulty(updated.getDifficulty());
                    existing.setDurationMin(updated.getDurationMin());
                    existing.setOutdoor(updated.isOutdoor());

                    CardioWorkout saved = repository.save(existing);
                    System.out.println("Обновлена кардио тренировка id=" + id);
                    return ResponseEntity.ok(saved);
                })
                .orElseGet(() -> {
                    System.out.println("Не найдена кардио тренировка для обновления: id=" + id);
                    return ResponseEntity.notFound().build();
                });
    }

    // DELETE — удалить по id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            System.out.println("Удалена кардио тренировка id=" + id);
            return ResponseEntity.noContent().build();
        } else {
            System.out.println("Не найдена кардио тренировка для удаления: id=" + id);
            return ResponseEntity.notFound().build();
        }
    }

    // GET по id — получить одну кардио тренировку
    @GetMapping("/{id}")
    public ResponseEntity<CardioWorkout> getById(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}