package com.jfr.projects.serviceNowClone.controller;

import com.jfr.projects.serviceNowClone.dto.tasks.ActivityDTO;
import com.jfr.projects.serviceNowClone.dto.tasks.IncidentDTO;
import com.jfr.projects.serviceNowClone.entity.tasks.ActivityEntity;
import com.jfr.projects.serviceNowClone.service.IncidentService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/incident")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173/")
public class IncidentController{

    private final IncidentService incidentService;

    @Getter
    @Setter
    @NoArgsConstructor
    private static class IncidentRequest {
        private IncidentDTO incident;
        private ActivityEntity activity;


    }

    @GetMapping
    public ResponseEntity<?> getAllIncidents(){
        List<IncidentDTO> incidents = incidentService.getAllIncidents();

        return ResponseEntity.ok(incidents);
    }

    @PostMapping
    public ResponseEntity<?> createIncident(@Valid @RequestBody IncidentDTO incidentDTO){
        IncidentDTO incident = incidentService.createIncident(incidentDTO);
        return new ResponseEntity<>(incident, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getIncidentById(@PathVariable Long id) throws Exception{
        IncidentDTO incident = incidentService.getIncidentById(id);
        return new ResponseEntity<>(incident, HttpStatus.OK);
    }

    @PutMapping()
    public ResponseEntity<?> updateIncident(@RequestBody IncidentRequest incidentRequest) throws Exception{
        IncidentDTO incident = incidentRequest.incident;
        ActivityEntity activity = incidentRequest.activity;

        IncidentDTO updatedIncident = incidentService.updateIncident(incident, activity);
        return new ResponseEntity<>(updatedIncident, HttpStatus.CREATED);
    }

}
