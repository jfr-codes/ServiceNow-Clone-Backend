package com.jfr.projects.serviceNowClone.entity.tasks;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@DiscriminatorValue("task_type")
public class IncidentEntity extends TaskEntity {
    @NotEmpty
    @NotNull
    private String openedBy;
    private String assignmentGroup;
    private String assignedTo;
    private String contactType;
    private String contactDetail;
    @NotEmpty
    @NotNull
    private String category;
    @NotEmpty
    @NotNull
    private String urgency;
    @NotEmpty
    @NotNull
    private String priority;
    @NotEmpty
    @NotNull
    private String impact;
    private String shortDescription;
    private String description;
    private String status;

    @PrePersist
    public void prePersist(){
        if (status == null) {
            status = "NEW";
        }
    }
}
