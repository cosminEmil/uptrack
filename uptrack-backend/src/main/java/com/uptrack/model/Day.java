package com.uptrack.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.time.LocalDate;

@Entity
@Data
public class Day extends BaseEntity {
    private Timestamp date;
    private String dateName;
    @ManyToOne
    private User user;
}
