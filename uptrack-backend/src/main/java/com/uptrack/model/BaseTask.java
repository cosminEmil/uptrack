package com.uptrack.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
public abstract class BaseTask extends BaseEntity {
    protected String name;
    protected boolean isCompleted;
    protected String notes;
}
