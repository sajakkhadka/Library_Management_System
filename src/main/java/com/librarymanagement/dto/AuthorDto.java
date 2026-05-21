package com.librarymanagement.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthorDto {
	
	private Long id;
	
	@NotBlank(message="First Name is required")
	private String firstName;
	@NotBlank(message="Last Name is required")
	private String lastName;

	private String bio;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}
	
	

}
