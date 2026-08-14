package com.example.demo.service;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.ProjectRequest;
import com.example.demo.dto.ProjectResponse;
import com.example.demo.entity.Project;
import com.example.demo.exception.ProjectNotFoundException;
import com.example.demo.exception.ProjectValidationException;
import com.example.demo.repository.ProjectRepository;

@Service
@Transactional
public class ProjectService {
 private final ProjectRepository projectRepository;

 public ProjectService(ProjectRepository projectRepository) {
     this.projectRepository = projectRepository;
 }

 @Transactional(readOnly = true)
 public List<ProjectResponse> findAll() {
     return projectRepository.findAll()
             .stream()
             .map(ProjectResponse::from)
             .toList();
 }

 @Transactional(readOnly = true)
 public ProjectResponse findById(Long projectId) {
     return ProjectResponse.from(getEntity(projectId));
 }

 @Transactional(readOnly = true)
 public Project getEntity(Long projectId) {
     return projectRepository.findById(projectId)
             .orElseThrow(() -> new ProjectNotFoundException(
                     "Project not found with id: " + projectId
             ));
 }

 @Transactional(readOnly = true)
 public Project getEntityByName(String projectName) {
     return projectRepository.findByProjectNameIgnoreCase(projectName)
             .orElseThrow(() -> new ProjectNotFoundException(
                     "Project not found with name: " + projectName
             ));
 }

 @Transactional(readOnly = true)
 public List<ProjectResponse> findByOwnerId(Long ownerId) {
     return projectRepository.findByOwnerId(ownerId)
             .stream()
             .map(ProjectResponse::from)
             .toList();
 }

 public ProjectResponse create(ProjectRequest request) {
     validateDates(request);

     if (projectRepository.existsByProjectNameIgnoreCase(
             request.projectName())) {
         throw new ProjectValidationException(
                 "A project with this name already exists"
         );
     }

     Project project = new Project(
             request.projectName().trim(),
             request.ownerId(),
             request.startDate(),
             request.endDate()
     );

     return ProjectResponse.from(projectRepository.save(project));
 }

 public ProjectResponse update(Long projectId, ProjectRequest request) {
     validateDates(request);

     Project project = getEntity(projectId);
     project.setProjectName(request.projectName().trim());
     project.setOwnerId(request.ownerId());
     project.setStartDate(request.startDate());
     project.setEndDate(request.endDate());

     return ProjectResponse.from(projectRepository.save(project));
 }

 public void delete(Long projectId) {
     Project project = getEntity(projectId);
     projectRepository.delete(project);
 }

 private void validateDates(ProjectRequest request) {
     if (request.endDate().isBefore(request.startDate())) {
         throw new ProjectValidationException(
                 "End date cannot be before start date"
         );
     }
 }
}
