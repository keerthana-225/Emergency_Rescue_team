package com.emergency.resource.repository;

import com.emergency.resource.entity.Resource;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ResourceRepository extends JpaRepository<Resource, Long> {

    List<Resource> findByAvailable(boolean available);
}