package com.example.demo.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.UserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

/**
* Implements the user business logic.
*
* @Service          -> marks this as a Spring-managed service bean.
* @RequiredArgsConstructor -> Lombok generates a constructor for all
*                             'final' fields. This gives us CONSTRUCTOR
*                             injection of UserRepository (the preferred
*                             DI style over field @Autowired).
*/
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService
{
private final UserRepository userRepository;
	
	public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
 
    // ---------- CREATE (Sign Up) ----------
    @Override
    public UserResponse createUser(UserRequest request) {
        // Business rule: email must be unique.
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    "Email already registered: " + request.getEmail());
        }
 
        // Convert request DTO -> entity
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // plain for now; hashing note below
        user.setProfile(request.getProfile());
        user.setRole(request.getRole());
 
        User saved = userRepository.save(user); // INSERT, returns row with generated id
        return toResponse(saved);               // entity -> response DTO
    }
 
    // ---------- READ ALL ----------
    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponse)   // convert each entity to a response DTO
                .collect(Collectors.toList());
    }
 
    // ---------- READ ONE ----------
    @Override
    public UserResponse getUserById(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));
        return toResponse(user);
    }
 
    // ---------- LOGIN ----------
    @Override
    public UserResponse login(LoginRequest request) {
        // Find by email; if absent -> not found.
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No user with email: " + request.getEmail()));
 
        // Check password (plain comparison for the prototype).
        if (!user.getPassword().equals(request.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        return toResponse(user);
    }
 
    // ---------- helper: Entity -> Response DTO (hides password) ----------
    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getProfile(),
                user.getRole()
        );
    }
    
    public User update(Integer id, User incoming) {
        User existing = userRepository.findById(id)     // <-- your real field name
            .orElseThrow(() -> new ResourceNotFoundException("User " + id + " not found"));
        existing.setName(incoming.getName());
        existing.setEmail(incoming.getEmail());
        existing.setPassword(incoming.getPassword());
        existing.setProfile(incoming.getProfile());
        existing.setRole(incoming.getRole());
        return userRepository.save(existing);
    }
 
    public void delete(Integer id) {
        if (!userRepository.existsById(id))
            throw new ResourceNotFoundException("User " + id + " not found");
        userRepository.deleteById(id);
    }

}
