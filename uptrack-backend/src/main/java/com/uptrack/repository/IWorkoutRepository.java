package com.uptrack.repository;

import com.uptrack.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IWorkoutRepository extends JpaRepository<Workout, Long> {
}
