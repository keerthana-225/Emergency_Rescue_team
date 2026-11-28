package com.emergency.incident.controller;

import com.emergency.incident.entity.Incident;
import com.emergency.incident.service.IncidentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/incidents")
public class IncidentController {

    private final IncidentService service;

    public IncidentController(
            IncidentService service
    ) {
        this.service = service;
    }

    @PostMapping
    public Incident createIncident(
            @RequestBody Incident incident
    ) {

        return service.createIncident(incident);
    }

    @GetMapping
    public List<Incident> getAllIncidents() {

        return service.getAllIncidents();
    }

    @GetMapping("/{id}")
    public Incident getIncident(
            @PathVariable Long id
    ) {

        return service.getIncident(id);
    }

    @PutMapping("/{id}/status")
    public Incident updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {

        return service.updateStatus(id, status);
    }
}