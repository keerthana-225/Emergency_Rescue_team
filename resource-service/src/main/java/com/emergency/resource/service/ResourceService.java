package com.emergency.resource.service;

import com.emergency.resource.entity.Resource;
import com.emergency.resource.repository.ResourceRepository;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ResourceService {

    private final ResourceRepository repository;

    public ResourceService(ResourceRepository repository) {
        this.repository = repository;
    }

    public Resource addResource(Resource resource) {

        resource.setAvailable(true);

        return repository.save(resource);
    }

    public List<Resource> getAvailableResources() {

        return repository.findByAvailable(true);
    }

    public Resource allocateResource(Long id) {

        Resource resource = repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Resource not found"
                        )
                );

        resource.setAvailable(false);

        return repository.save(resource);
    }
}