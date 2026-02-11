package com.uptrack.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class ToDo extends BaseTask {
    @OneToMany
    private List<Task> tasks;
}
