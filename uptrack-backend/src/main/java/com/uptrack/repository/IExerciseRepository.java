package com.uptrack.repository;

import com.uptrack.model.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IExerciseRepository extends JpaRepository<Exercise, Long> {
}
