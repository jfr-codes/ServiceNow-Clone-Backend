package com.jfr.projects.serviceNowClone.entity.tasks;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ActivityEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String actor;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime date;
    private String message;
    private Long taskId;

}
