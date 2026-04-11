package com.jfr.projects.serviceNowClone.service;


import com.jfr.projects.serviceNowClone.dto.tasks.ActivityDTO;
import com.jfr.projects.serviceNowClone.dto.tasks.IncidentDTO;
import com.jfr.projects.serviceNowClone.entity.tasks.ActivityEntity;
import com.jfr.projects.serviceNowClone.entity.tasks.IncidentEntity;
import com.jfr.projects.serviceNowClone.exception.RecordNotFoundException;
import com.jfr.projects.serviceNowClone.repository.IncidentRepository;
import com.jfr.projects.serviceNowClone.util.Utility;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class IncidentService {

    private static final Logger log = LoggerFactory.getLogger(IncidentService.class);
    private final IncidentRepository incidentRepository;

    private IncidentEntity toEntity(IncidentDTO dto){
        return IncidentEntity.builder()
                .assignedTo(dto.getAssignedTo())
                .category(dto.getCategory())
                .assignmentGroup(dto.getAssignmentGroup())
                .closureDate(dto.getClosureDate())
                .contactDetail(dto.getContactDetail())
                .contactType(dto.getContactType())
                .createdOn(dto.getCreatedOn())
                .description(dto.getDescription())
                .impact(dto.getImpact())
                .priority(dto.getPriority())
                .number(dto.getNumber())
                .openedBy(dto.getOpenedBy())
                .status(dto.getStatus())
                .resolvedDate(dto.getResolvedDate())
                .updatedOn(dto.getUpdatedOn())
                .urgency(dto.getUrgency())
                .shortDescription(dto.getShortDescription())
//               .activities(dto.getActivities())
                .build();
    }
    private IncidentDTO toDTO(IncidentEntity entity){
        return IncidentDTO.builder()
                .id(entity.getId())
                .assignedTo(entity.getAssignedTo())
                .category(entity.getCategory())
                .assignmentGroup(entity.getAssignmentGroup())
                .closureDate(entity.getClosureDate())
                .contactDetail(entity.getContactDetail())
                .contactType(entity.getContactType())
                .createdOn(entity.getCreatedOn())
                .description(entity.getDescription())
                .impact(entity.getImpact())
                .priority(entity.getPriority())
                .number(entity.getNumber())
                .openedBy(entity.getOpenedBy())
                .status(entity.getStatus())
                .resolvedDate(entity.getResolvedDate())
                .updatedOn(entity.getUpdatedOn())
                .urgency(entity.getUrgency())
                .shortDescription(entity.getShortDescription())
                .activities(entity.getActivities())
                .build();
    }

//    Get All Incidents;
    public List<IncidentDTO> getAllIncidents() {
        List<IncidentEntity> incidents = incidentRepository.findAll();
        return incidents.stream().map(this::toDTO).toList();
    }

//    Create Incident
    public IncidentDTO createIncident(IncidentDTO incidentDTO){
        IncidentEntity incidentEntity = incidentRepository.save(toEntity(incidentDTO));
        incidentEntity.setNumber("INC000" + incidentEntity.getId());
        // Creating first activity:
        ActivityEntity firstActivity = new ActivityEntity();
        firstActivity.setActor("System");
        firstActivity.setDate(incidentEntity.getCreatedOn());
        firstActivity.setMessage("New Incident has been created on " + incidentEntity.getCreatedOn());
        firstActivity.setTaskId(incidentEntity.getId());
        ArrayList<ActivityEntity> firstActivityList = new ArrayList<>();
        firstActivityList.add(firstActivity);
        incidentEntity.setActivities(firstActivityList);

        incidentEntity = incidentRepository.save(incidentEntity);

        log.info("Incident Created: {}", incidentEntity);

        return toDTO(incidentEntity);
    }

//    Get Incident By id;
    public IncidentDTO getIncidentById(Long id) throws Exception {
        IncidentEntity incident = incidentRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("No Incident found with id: " + id));
        return toDTO(incident);
    }

//    Update Incident;
    public IncidentDTO updateIncident(IncidentDTO incidentDTO, ActivityEntity activityEntity) throws Exception{

        IncidentEntity existing = incidentRepository.findById(incidentDTO.getId()).orElseThrow(() -> new RecordNotFoundException("No Incident found with id: " + incidentDTO.getId()));
        existing.setCategory(incidentDTO.getCategory());
        existing.setImpact(incidentDTO.getImpact());
        existing.setDescription(incidentDTO.getDescription());
        existing.setAssignedTo(incidentDTO.getAssignedTo());
        existing.setAssignmentGroup(incidentDTO.getAssignmentGroup());
        existing.setContactDetail(incidentDTO.getContactDetail());
        existing.setContactType(incidentDTO.getContactType());
        existing.setPriority(incidentDTO.getPriority());
        existing.setShortDescription(incidentDTO.getShortDescription());
        existing.setStatus(incidentDTO.getStatus());
        existing.setUrgency(incidentDTO.getUrgency());

        existing.getActivities().add(activityEntity);

        return toDTO(existing);
    }
}
