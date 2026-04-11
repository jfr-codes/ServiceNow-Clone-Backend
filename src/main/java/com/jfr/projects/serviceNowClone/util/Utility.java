package com.jfr.projects.serviceNowClone.util;

import com.jfr.projects.serviceNowClone.dto.tasks.ActivityDTO;
import com.jfr.projects.serviceNowClone.entity.tasks.ActivityEntity;

public class Utility {

    public static ActivityEntity dtoToEntity(ActivityDTO activityDTO){
        return ActivityEntity.builder()
                .actor(activityDTO.getActor())
                .message(activityDTO.getMessage())
                .build();
    }

}
