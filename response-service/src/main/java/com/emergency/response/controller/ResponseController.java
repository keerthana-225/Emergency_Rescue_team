package com.emergency.response.controller;

import com.emergency.response.entity.Response;
import com.emergency.response.service.ResponseService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/responses")
public class ResponseController {

    private final ResponseService service;

    public ResponseController(
            ResponseService service
    ) {
        this.service = service;
    }

    @PostMapping
    public Response assignResponder(
            @RequestBody Response response
    ) {

        return service.assignResponder(response);
    }

    @GetMapping
    public List<Response> getAllResponses() {

        return service.getAllResponses();
    }

    @GetMapping("/incident/{incidentId}")
    public List<Response> getResponsesByIncident(
            @PathVariable Long incidentId
    ) {

        return service.getResponsesByIncident(incidentId);
    }

    @PutMapping("/{id}/status")
    public Response updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {

        return service.updateResponseStatus(
                id,
                status
        );
    }
}