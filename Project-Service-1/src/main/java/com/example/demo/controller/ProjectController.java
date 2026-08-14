package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.IssueClient;
import com.example.demo.client.IssueSummary;
import com.example.demo.dto.ProjectRequest;
import com.example.demo.dto.ProjectResponse;
import com.example.demo.entity.Project;
import com.example.demo.service.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

	 private final ProjectService projectService;

	    public ProjectController(ProjectService projectService) {
	        this.projectService = projectService;
	    }

	    @GetMapping
	    public ResponseEntity<List<ProjectResponse>> getAllProjects() {
	        return ResponseEntity.ok(projectService.findAll());
	    }

	    @GetMapping("/{projectId}")
	    public ResponseEntity<ProjectResponse> getProjectById(
	            @PathVariable Long projectId) {

	        return ResponseEntity.ok(projectService.findById(projectId));
	    }

	    @PostMapping
	    public ResponseEntity<ProjectResponse> createProject(
	            @Valid @RequestBody ProjectRequest request) {

	        ProjectResponse response = projectService.create(request);

	        return ResponseEntity
	                .status(HttpStatus.CREATED)
	                .body(response);
	    }

	    @PutMapping("/{projectId}")
	    public ResponseEntity<ProjectResponse> updateProject(
	            @PathVariable Long projectId,
	            @Valid @RequestBody ProjectRequest request) {

	        return ResponseEntity.ok(
	                projectService.update(projectId, request));
	    }

	    @DeleteMapping("/{projectId}")
	    public ResponseEntity<Void> deleteProject(
	            @PathVariable Long projectId) {

	        projectService.delete(projectId);
	        return ResponseEntity.noContent().build();
	    }
}