package com.jfr.projects.serviceNowClone.dto.tasks;

import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class ActivityDTO {

    private Long id;
    private String actor;
    private LocalDateTime date;
    private String message;
}
