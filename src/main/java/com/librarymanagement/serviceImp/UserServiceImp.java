package com.librarymanagement.serviceImp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.librarymanagement.dto.request.UserRequest;
import com.librarymanagement.dto.response.UserResponse;
import com.librarymanagement.model.Role;
import com.librarymanagement.model.User;
import com.librarymanagement.repository.RoleRepository;
import com.librarymanagement.repository.UserRepository;
import com.librarymanagement.service.UserService;
@Service
public class UserServiceImp implements UserService{
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private RoleRepository roleRepo;

	@Override
	public void addUser(UserRequest aa) {
		// TODO Auto-generated method stub
		User mm=new User();
		mm.setId(aa.getId());
		mm.setFirstName(aa.getFirstName());
		mm.setLastName(aa.getLastName());
		mm.setAddress(aa.getAddress());
		mm.setEmail(aa.getEmail());
		mm.setUsername(aa.getUsername());
		mm.setPassword(aa.getPassword());
		List<Role> roles= roleRepo.findAllById(aa.getRoleId());
		mm.setRoles(roles);
		userRepo.save(mm);
	}

	@Override
	public void deleteUser(Long id) {
		// TODO Auto-generated method stub
		userRepo.deleteById(id);
	}

	@Override
	public void updateUser(UserResponse aa) {
		// TODO Auto-generated method stub
		User rr=userRepo.findById(aa.getId()).orElseThrow();
		
		rr.setFirstName(aa.getFirstName());
		rr.setLastName(aa.getLastName());
		rr.setAddress(aa.getAddress());
		rr.setEmail(aa.getEmail());
		rr.setUsername(aa.getUsername());
		List<Role> roles= roleRepo.findAllById(aa.getRoleId());
		rr.setRoles(roles);
	}

	@Override
	public List<UserResponse> getAllUser() {
		List<User> aa=userRepo.findAll();
		List<UserResponse> mm=aa.stream().
								map(userData ->
								{
								UserResponse qq=new UserResponse();
								qq.setId(userData.getId());
								qq.setFirstName(userData.getFirstName());
								qq.setFullName(userData.getFirstName() +  "" + userData.getLastName());
								qq.setLastName(userData.getLastName());
								qq.setEmail(userData.getEmail());
								qq.setAddress(userData.getAddress());
								List<Long> roleId=userData.getRoles().
												stream().
												map(Role::getId)
												.toList();	
								qq.setRoleId(roleId);
								return qq;
								}).toList();
		return mm;
	}

	@Override
	public UserResponse getUserById(Long id) {
		User aa=userRepo.findById(id).orElseThrow();
		UserResponse aq=new UserResponse();
		aq.setId(aa.getId());
		aq.setFullName(aa.getFirstName() +" "+aa.getLastName());
		aq.setEmail(aa.getEmail());
		aq.setAddress(aa.getAddress());
		List<Long> roleId=aa.getRoles().
				stream().
				map(Role::getId)
				.toList();
		aq.setUsername(aq.getUsername());
		aq.setRoleId(roleId);
		return aq;
	}
}
