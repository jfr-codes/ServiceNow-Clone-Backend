package com.jfr.projects.serviceNowClone.entity.tasks;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "task_type", discriminatorType = DiscriminatorType.STRING)
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public abstract class TaskEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    protected Long id;
    protected String number;
    @CreationTimestamp
    @Column(updatable = false)
    protected LocalDateTime createdOn;
    @UpdateTimestamp
    protected LocalDateTime updatedOn;
    protected LocalDateTime resolvedDate;
    protected LocalDateTime closureDate;
    @OneToMany(cascade = CascadeType.ALL)
    protected List<ActivityEntity> activities = new ArrayList<>();
}
