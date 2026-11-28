package com.emergency.response.service;

import com.emergency.response.entity.Response;
import com.emergency.response.repository.ResponseRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ResponseService {

    private final ResponseRepository repository;

    public ResponseService(ResponseRepository repository) {
        this.repository = repository;
    }

    public Response assignResponder(Response response) {

        response.setStatus("ASSIGNED");

        return repository.save(response);
    }

    public List<Response> getAllResponses() {

        return repository.findAll();
    }

    public List<Response> getResponsesByIncident(Long incidentId) {

        return repository.findByIncidentId(incidentId);
    }

    public Response updateResponseStatus(
            Long id,
            String status
    ) {

        Response response = repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Response not found"
                        )
                );

        response.setStatus(status);

        return repository.save(response);
    }
}