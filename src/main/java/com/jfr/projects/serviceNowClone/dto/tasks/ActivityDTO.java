package com.jfr.projects.serviceNowClone.dto.tasks;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ActivityDTO {

    private Long id;
    private String actor;
    private LocalDateTime date;
    private String message;
}
