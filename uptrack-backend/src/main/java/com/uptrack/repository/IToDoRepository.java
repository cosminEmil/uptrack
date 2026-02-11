package com.uptrack.repository;

import com.uptrack.model.ToDo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IToDoRepository extends JpaRepository<ToDo, Long> {
}
