package com.librarymanagement.service;

import java.util.List;

import com.librarymanagement.dto.request.UserRequest;
import com.librarymanagement.dto.response.UserResponse;

public interface UserService {
	void addUser(UserRequest aa);
	void deleteUser(Long id);
	void updateUser(UserResponse aa);
	List<UserResponse> getAllUser();
	UserResponse getUserById(Long id);
	

}
