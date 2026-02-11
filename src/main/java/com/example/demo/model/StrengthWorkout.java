package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "strength_workout")
public class StrengthWorkout extends WorkoutPlan {

    private int setsCount;

    public StrengthWorkout() {
        super();
    }

    public StrengthWorkout(String name, int difficulty, int durationMin, int setsCount) {
        super(name, difficulty, durationMin);
        this.setsCount = setsCount;
    }

    public int getSetsCount() {
        return setsCount;
    }

    public void setSetsCount(int setsCount) {
        this.setsCount = setsCount;
    }

    @Override
    public String toString() {
        return "StrengthWorkout{" +
                "setsCount=" + setsCount +
                "} " + super.toString();
    }
}