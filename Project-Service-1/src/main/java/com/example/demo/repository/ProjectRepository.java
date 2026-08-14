package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Project;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByOwnerId(Long ownerId);

    Optional<Project> findByProjectNameIgnoreCase(String projectName);

    boolean existsByProjectNameIgnoreCase(String projectName);
}