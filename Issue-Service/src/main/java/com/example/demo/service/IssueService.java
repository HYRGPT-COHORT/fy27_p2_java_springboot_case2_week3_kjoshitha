
package com.example.demo.service;

import com.example.demo.dto.IssueRequest;
import com.example.demo.dto.UpdateIssueRequest;
import com.example.demo.entity.Issue;
import com.example.demo.entity.IssueStatus;
import com.example.demo.exception.IssueNotFoundException;
import com.example.demo.repository.IssueRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IssueService {

    private final IssueRepository issueRepository;

    public IssueService(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    public Issue createIssue(IssueRequest request) {
        LocalDateTime now = LocalDateTime.now();

        Issue issue = new Issue();
        issue.setSummary(request.summary());
        issue.setProjectId(request.projectId());
        issue.setDescription(request.description());
        issue.setPriority(request.priority());
        issue.setAssigneeId(request.assigneeId());
        issue.setOwnerId(request.ownerId());
        issue.setStatus(
                request.status() == null
                        ? IssueStatus.OPEN
                        : request.status()
        );
        issue.setCreatedDate(now);
        issue.setLastUpdatedDate(now);
        issue.setComments(request.comments());

        return issueRepository.save(issue);
    }

    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    public Issue getIssueById(Long issueId) {
        return issueRepository.findById(issueId)
                .orElseThrow(() -> new IssueNotFoundException(issueId));
    }

    public List<Issue> getIssuesByProject(Long projectId) {
        return issueRepository.findByProjectId(projectId);
    }

    public List<Issue> getIssuesByOwner(Long ownerId) {
        return issueRepository.findByOwnerId(ownerId);
    }

    public List<Issue> getIssuesByAssignee(Long assigneeId) {
        return issueRepository.findByAssigneeId(assigneeId);
    }

    public Issue updateIssue(Long issueId, UpdateIssueRequest request) {
        Issue issue = getIssueById(issueId);

        if (request.summary() != null) {
            if (request.summary().isBlank()) {
                throw new IllegalArgumentException("Summary cannot be blank");
            }
            issue.setSummary(request.summary());
        }

        if (request.description() != null) {
            issue.setDescription(request.description());
        }

        if (request.priority() != null) {
            issue.setPriority(request.priority());
        }

        if (request.assigneeId() != null) {
            issue.setAssigneeId(request.assigneeId());
        }

        if (request.ownerId() != null) {
            issue.setOwnerId(request.ownerId());
        }

        if (request.status() != null) {
            issue.setStatus(request.status());
        }

        if (request.comments() != null) {
            issue.setComments(request.comments());
        }

        issue.setLastUpdatedDate(LocalDateTime.now());

        return issueRepository.save(issue);
    }
}
