package com.uptrack.repository;

import com.uptrack.model.Day;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDayRepository extends JpaRepository<Day, Long> {
}
