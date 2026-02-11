package com.uptrack.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Exercise extends BaseTask {
    private int reps;
    private int caloriesBurned;
    @ManyToOne
    private Workout workout;
}
