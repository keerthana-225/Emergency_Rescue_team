package com.emergency.resource.controller;

import com.emergency.resource.entity.Resource;
import com.emergency.resource.service.ResourceService;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/resources")
public class ResourceController {

    private final ResourceService service;

    public ResourceController(ResourceService service) {
        this.service = service;
    }

    @PostMapping
    public Resource addResource(@RequestBody Resource resource) {

        return service.addResource(resource);
    }

    @GetMapping("/available")
    public List<Resource> getAvailableResources() {

        return service.getAvailableResources();
    }

    @PutMapping("/{id}/allocate")
    public Resource allocateResource(@PathVariable Long id) {

        return service.allocateResource(id);
    }
}