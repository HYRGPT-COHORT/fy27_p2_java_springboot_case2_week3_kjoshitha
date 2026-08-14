package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>
{
	/**
     * Custom "derived query". Spring reads the METHOD NAME and builds the SQL:
     *   findByEmail -> SELECT * FROM user WHERE email = ?
     * We need this for the LOGIN endpoint (authenticate by email).
     * Optional<> means the result may or may not be present (safer than null).
     */
    Optional<User> findByEmail(String email);
 
    /**
     * Used later for the "issues by username" inter-service endpoint.
     *   findByName -> SELECT * FROM user WHERE name = ?
     */
    Optional<User> findByName(String name);
 
    /**
     * Handy for validation during Sign Up:
     * check if an email is already registered before inserting.
     *   existsByEmail -> SELECT COUNT(*) > 0 ... WHERE email = ?
     */
    boolean existsByEmail(String email);
 

}
