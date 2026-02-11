package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "cardio_workout")
public class CardioWorkout extends WorkoutPlan {

    private boolean isOutdoor;

    public CardioWorkout() {
        super();
    }

    public CardioWorkout(String name, int difficulty, int durationMin, boolean isOutdoor) {
        super(name, difficulty, durationMin);
        this.isOutdoor = isOutdoor;
    }

    public boolean isOutdoor() {
        return isOutdoor;
    }

    public void setOutdoor(boolean isOutdoor) {
        this.isOutdoor = isOutdoor;
    }

    @Override
    public String toString() {
        return "CardioWorkout{" +
                "isOutdoor=" + isOutdoor +
                "} " + super.toString();
    }
}