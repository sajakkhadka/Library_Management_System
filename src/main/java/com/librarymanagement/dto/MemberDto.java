package com.librarymanagement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MemberDto {
	private Long id;
	@NotBlank(message="First Name is required")
	private String firstName;
	@NotBlank(message="Last Name is required")
	private String lastName;
	@Email
	@NotBlank(message="Provide a valid email address")
	private String email;
	@NotBlank(message="Phone is invalid")
	private String phoneNumber;
	@NotNull(message="Date is required")
	private LocalDate membershipDate;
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public LocalDate getMembershipDate() {
		return membershipDate;
	}
	public void setMembershipDate(LocalDate membershipDate) {
		this.membershipDate = membershipDate;
	}
	
	

}
