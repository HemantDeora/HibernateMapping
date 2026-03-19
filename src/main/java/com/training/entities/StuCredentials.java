package com.training.entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CurrentTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "stu_credentials")
public class StuCredentials {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(unique = true,nullable = false)
	private String email;
	@Column(nullable = false)
	private String password;
	
	@OneToOne(cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.LAZY)
	@JoinColumn(name="profile_id")
	private Student stuProfile;
	
	@CurrentTimestamp
	private LocalDateTime createdAt;
	
	public StuCredentials() {
	}

	public StuCredentials(String email, String password, Student stuProfile) {
		this.email = email;
		this.password = password;
		this.stuProfile = stuProfile;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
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


	public Student getStuProfile() {
		return stuProfile;
	}

	public void setStuProfile(Student stuProfile) {
		this.stuProfile = stuProfile;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "StuCredentials [id=" + id + ", email=" + email + ", password=" + password 
				+ ", stuProfile=" + 
				stuProfile!=null ? String.valueOf(stuProfile.getProfileId()) : "null"
				+ ", createdAt=" + createdAt + "]";
	}

	
}
