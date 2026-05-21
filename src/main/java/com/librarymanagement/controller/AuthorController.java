package com.librarymanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.librarymanagement.dto.AuthorDto;

import com.librarymanagement.service.AuthorService;

import jakarta.validation.Valid;

@Controller

public class AuthorController {
	
	@Autowired
	private AuthorService authorService;
	
	@GetMapping("/addAuthor")
	public String getAddAuthor(Model m) {
		AuthorDto aa=new AuthorDto();
		m.addAttribute("user", aa);
		return "Author/AddAuthor";
	}
	
	@PostMapping("addAuthorr")
	public String postAddAuthor(@Valid @ModelAttribute("user") AuthorDto aa ,BindingResult result) {
		
		
		if(result.hasErrors()) {
			return "Author/AddAuthor";
		}
		authorService.addAuthor(aa);
		return "Dashboard";
		
	}
	
	
	@GetMapping("/getAuthorList")
	public String getAuthorList(@RequestParam(name="page",defaultValue="0", required=false) int page,
								@RequestParam(name="pageSize", defaultValue="5",required=false) int pageSize,
								@RequestParam(name="sortField", defaultValue="firstName") String sortField,
								@RequestParam(name="sortDir", defaultValue="asc") String sortDir,
								Model m) {
		
		Sort sort=sortDir.equalsIgnoreCase("asc") ?
				Sort.by(sortField).ascending():
				Sort.by(sortField).descending();
				
		
		Pageable pageable=PageRequest.of(page,pageSize,sort);
		
		m.addAttribute("data",authorService.getAllAuthor(pageable));
		return "Author/AuthorList";
	}
	
	
	@GetMapping("/authorDelete")
	public String deleteAuthor(@RequestParam("id") Long id, RedirectAttributes m) {	
		authorService.deleteAuthor(id);	
		m.addFlashAttribute("message_delete","Author Deleted Succesfully");
		return "redirect:getAuthorList";
	}
	
	
	@GetMapping("/authorEdit")
		public String getEditForm(@RequestParam("id") Long id,Model m) {
			m.addAttribute("user",authorService.getAuthorById(id));
			return "Author/EditAuthor";
		}
	
	@PostMapping("/authorEdits")
		public String postAuthorEdits(@ModelAttribute AuthorDto aa, RedirectAttributes m) {
		authorService.addAuthor(aa);
		m.addFlashAttribute("message_edit", "Author has been edited sucessfully");
		return "redirect:getAuthorList";
	}
	}
	

