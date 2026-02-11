package com.uptrack.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Task extends BaseTask {
    @ManyToOne
    private ToDo toDoList;
}
