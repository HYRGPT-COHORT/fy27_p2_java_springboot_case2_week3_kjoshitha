package com.example.demo.dto;



import com.example.demo.entity.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserRequest 
{
	@NotBlank(message = "Name is required")
    private String name;
 
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;
 
    @NotBlank(message = "Password is required")
    private String password;
 
    // Optional profile image path/URL -> no validation needed
    private String profile;
 
    @NotNull(message = "Role is required (PROJECT_OWNER or ASSIGNEE)")
    private Role role;
 
	public String getName() {
		return name;
	}
 
	public void setName(String name) {
		this.name = name;
	}
 
	public String getEmail() {
		return email;
	}
 
	public void setEmail(String email) {
		this.email = email;
	}
 
	public String getPassword() {
		return password;
	}
 
	public void setPassword(String password) {
		this.password = password;
	}
 
	public String getProfile() {
		return profile;
	}
 
	public void setProfile(String profile) {
		this.profile = profile;
	}
 
	public Role getRole() {
		return role;
	}
 
	public void setRole(Role role) {
		this.role = role;
	}
 
	@Override
	public String toString() {
		return "UserRequest [name=" + name + ", email=" + email + ", password=" + password + ", profile=" + profile
				+ ", role=" + role + "]";
	}
 
	public UserRequest(@NotBlank(message = "Name is required") String name,
			@NotBlank(message = "Email is required") @Email(message = "Email must be valid") String email,
			@NotBlank(message = "Password is required") String password, String profile,
			@NotNull(message = "Role is required (PROJECT_OWNER or ASSIGNEE)") Role role) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.profile = profile;
		this.role = role;
	}
 
	public UserRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
 

}
