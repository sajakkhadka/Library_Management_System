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
import org.springframework.web.bind.annotation.RequestParam;


import com.librarymanagement.dto.MemberDto;

import com.librarymanagement.service.MemberService;

import jakarta.validation.Valid;

@Controller
public class MemberController {

	@Autowired
	private MemberService memberService;
	
	@GetMapping("/addMember")
	public String addMember(Model m) {
		MemberDto aa=new MemberDto();
		m.addAttribute("validData",aa);
		return "Member/AddMember";
	}
	
	
	@PostMapping("/postAddMember")
	public String postAddMember(@Valid @ModelAttribute("validData") MemberDto aa, BindingResult result) {
		
		if(result.hasErrors()) {
			return "Member/AddMember";
		}
		memberService.addMember(aa);
		return "Dashboard";
	}
	
	
	@GetMapping("/memberList")
	public String getMemberList(@RequestParam(name="pageSize", defaultValue="5", required=false) int pageSize,
								@RequestParam(name="page" ,defaultValue="0" ,required=false) int page,
								@RequestParam(name="sortDir" ,required=false, defaultValue="ASC" ) String sortDir,
								@RequestParam(name="sortField", required=false, defaultValue="firstName") String sortField,
								Model m) {
		

		Sort sort=sortDir.equalsIgnoreCase("asc") ?
				Sort.by(sortField).ascending():
				Sort.by(sortField).descending();
		
		Pageable pageable=PageRequest.of(page, pageSize,sort);
		m.addAttribute("data",memberService.getMemebrList(pageable));
		return "Member/MemberList";
	}
	
	
	@GetMapping("/deleteMember")
	public String  getDeleteMapping(@RequestParam("id") Long id) {
		memberService.deleteMemeber(id);
		return "redirect:memberList";
	}
	
	@GetMapping("/editMember")
	public String postEditMember(@RequestParam("id") Long id,Model m) {
		m.addAttribute("data",memberService.getMemberById(id));
		return "Member/EditMember";
	}
	
	@PostMapping("/postEditMember")
	public String EditMember(@ModelAttribute MemberDto aa) {
		memberService.updateMember(aa);
		return "redirect:memberList";
	}
	
	
	
	

}
