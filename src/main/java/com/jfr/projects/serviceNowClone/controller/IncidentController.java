package com.jfr.projects.serviceNowClone.controller;

import com.jfr.projects.serviceNowClone.dto.tasks.IncidentDTO;
import com.jfr.projects.serviceNowClone.service.IncidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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

}
