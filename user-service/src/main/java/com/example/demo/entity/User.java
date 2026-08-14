package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user")   
@Data                    
@NoArgsConstructor       
@AllArgsConstructor
public class User 
{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
    @Column(name = "user_id")
    private Integer userId;
 
    @Column(name = "name", nullable = false)
    private String name;
 
    @Column(name = "email", nullable = false, unique = true)
    private String email;
 
    @Column(name = "password", nullable = false)
    private String password;
 
    @Column(name = "profile")   // optional profile image path/URL
    private String profile;
 
    /**
     * @Enumerated(ORDINAL) stores the enum's position number (0 or 1)
     * to match the TINYINT column in the database.
     */
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "role", nullable = false)
    private Role role;
 
	public Integer getUserId() {
		return userId;
	}
 
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
 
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
		return "User [userId=" + userId + ", name=" + name + ", email=" + email + ", password=" + password
				+ ", profile=" + profile + ", role=" + role + "]";
	}
 
	public User(Integer userId, String name, String email, String password, String profile, Role role) {
		super();
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.password = password;
		this.profile = profile;
		this.role = role;
	}
 
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
 

}
