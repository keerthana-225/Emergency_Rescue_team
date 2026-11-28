package com.emergency.incident.service;

import com.emergency.incident.entity.Incident;
import com.emergency.incident.repository.IncidentRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class IncidentService {

    private final IncidentRepository repository;

    public IncidentService(IncidentRepository repository) {
        this.repository = repository;
    }

    public Incident createIncident(Incident incident) {

        incident.setStatus("REPORTED");

        return repository.save(incident);
    }

    public List<Incident> getAllIncidents() {

        return repository.findAll();
    }

    public Incident getIncident(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Incident not found"
                ));
    }

    public Incident updateStatus(
            Long id,
            String status
    ) {

        Incident incident = getIncident(id);

        incident.setStatus(status);

        return repository.save(incident);
    }
}