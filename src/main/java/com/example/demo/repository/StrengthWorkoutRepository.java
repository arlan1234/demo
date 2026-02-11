package com.example.demo.repository;

import com.example.demo.model.StrengthWorkout;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StrengthWorkoutRepository extends JpaRepository<StrengthWorkout, Integer> {
}