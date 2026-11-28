package com.emergency.response.repository;

import com.emergency.response.entity.Response;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResponseRepository
        extends JpaRepository<Response, Long> {

    List<Response> findByIncidentId(Long incidentId);

    List<Response> findByStatus(String status);
}