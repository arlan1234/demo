/*
package com.example.demo.controller;

import com.example.demo.model.WorkoutPlan;
import com.example.demo.model.StrengthWorkout;
import com.example.demo.model.CardioWorkout;
import com.example.demo.repository.WorkoutPlanRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutPlanController {

    private final WorkoutPlanRepository workoutPlanRepository;

    public WorkoutPlanController(WorkoutPlanRepository workoutPlanRepository) {
        this.workoutPlanRepository = workoutPlanRepository;
    }

    // READ all
    @GetMapping
    public List<WorkoutPlan> getAllWorkouts() {
        return workoutPlanRepository.findAll();
    }

    // READ one
    @GetMapping("/{id}")
    public ResponseEntity<WorkoutPlan> getWorkoutById(@PathVariable Integer id) {
        return workoutPlanRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // CREATE
    @PostMapping
    public WorkoutPlan createWorkout(@RequestBody WorkoutPlan workout) {
        return workoutPlanRepository.save(workout);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<WorkoutPlan> updateWorkout(@PathVariable Integer id, @RequestBody WorkoutPlan updatedWorkout) {
        return workoutPlanRepository.findById(id)
                .map(existing -> {
                    existing.setName(updatedWorkout.getName());
                    existing.setDifficulty(updatedWorkout.getDifficulty());
                    existing.setDurationMin(updatedWorkout.getDurationMin());

                    // Важно: тип не меняем, только общие поля
                    if (existing instanceof StrengthWorkout s && updatedWorkout instanceof StrengthWorkout us) {
                        s.setSetsCount(us.getSetsCount());
                    } else if (existing instanceof CardioWorkout c && updatedWorkout instanceof CardioWorkout uc) {
                        c.setOutdoor(uc.isOutdoor());
                    }

                    return ResponseEntity.ok(workoutPlanRepository.save(existing));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkout(@PathVariable Integer id) {
        if (workoutPlanRepository.existsById(id)) {
            workoutPlanRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
*/
