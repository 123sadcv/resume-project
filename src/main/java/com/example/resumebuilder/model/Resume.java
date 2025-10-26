package com.example.resumebuilder.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "resumes")
public class Resume {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String fullName;
	private String email;
	private String phone;

	@Column(length = 2000)
	private String summary;

	@ElementCollection
	@CollectionTable(name = "resume_skills", joinColumns = @JoinColumn(name = "resume_id"))
	@Column(name = "skill")
	private List<String> skills;

	// Constructors
	public Resume() {
	}

	public Resume(String fullName, String email, String phone, String summary, List<String> skills) {
		this.fullName = fullName;
		this.email = email;
		this.phone = phone;
		this.summary = summary;
		this.skills = skills;
	}

	// Getters and setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public List<String> getSkills() {
		return skills;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
}
