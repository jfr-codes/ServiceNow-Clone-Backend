package com.jfr.projects.serviceNowClone.dto.tasks;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class IncidentDTO extends TaskDTO {

    private String openedBy;
    private String assignmentGroup;
    private String assignedTo;
    private String contactType;
    private String contactDetail;
    private String category;
    private String urgency;
    private String priority;
    private String impact;
    private String shortDescription;
    private String description;
    private String status;

}
