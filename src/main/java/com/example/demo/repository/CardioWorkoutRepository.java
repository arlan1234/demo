package com.example.demo.repository;

import com.example.demo.model.CardioWorkout;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardioWorkoutRepository extends JpaRepository<CardioWorkout, Integer> {
}