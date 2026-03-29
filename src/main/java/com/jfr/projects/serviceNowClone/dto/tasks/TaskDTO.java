package com.jfr.projects.serviceNowClone.dto.tasks;

import com.jfr.projects.serviceNowClone.entity.tasks.ActivityEntity;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public abstract class TaskDTO {
    protected Long id;
    protected String number;
    protected LocalDateTime createdOn;
    protected LocalDateTime updatedOn;
    protected LocalDateTime resolvedDate;
    protected LocalDateTime closureDate;
    protected List<ActivityEntity> activities;
}
