package com.librarymanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.librarymanagement.dto.request.UserRequest;
import com.librarymanagement.service.UserService;

import jakarta.validation.Valid;
@Controller
public class UserController {
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private UserService userService;
	
	@GetMapping({"/","/getLogin"})
	public String getUser(Model m) {
		return "Login/Login";
	}
	/*
	@PostMapping("/postLogin")
	public String getPostLogin(@Valid @ModelAttribute("aa") UserRequest data, BindingResult result) {
		
		if(result.hasErrors()) {
			return "Login/Login";
		}
		
		return "Dashboard";
	}
	*/
	
	
	@GetMapping("/register")
	public String getRegisterPage(Model m) {
		UserRequest mm=new UserRequest();
		m.addAttribute("data_msg",mm);
		return "Login/Register";
	}
	
	
	@PostMapping("/postRegister")
	public String postRegisterPage(@Valid @ModelAttribute("mm") UserRequest userrequest,Model m,BindingResult result) {
	
		if(result.hasErrors()) {
		return "Login/Register";
		}
		else {
			userrequest.setPassword(passwordEncoder.encode(userrequest.getPassword()));
			userService.addUser(userrequest);
			m.addAttribute("message_success","The user has been registered");
			return "Login/Login";
		}
	}
	
	@GetMapping("/dashboard")
	public String getDashboardPage() {
		return "Dashboard";
	}

}
