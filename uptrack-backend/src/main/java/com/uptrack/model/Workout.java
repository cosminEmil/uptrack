package com.uptrack.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Workout extends BaseEntity{
    @OneToMany
    private List<Exercise> exercises;

}
