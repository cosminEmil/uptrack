package com.uptrack.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class User extends BaseEntity {
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String password;
    @OneToMany(mappedBy = "user")
    private List<Day> days = new ArrayList<>();
}
