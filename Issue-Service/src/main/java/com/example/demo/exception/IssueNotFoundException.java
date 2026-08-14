package com.example.demo.exception;

public class IssueNotFoundException extends RuntimeException {

    public IssueNotFoundException(Long issueId) {
        super("Issue not found with ID: " + issueId);
    }
}