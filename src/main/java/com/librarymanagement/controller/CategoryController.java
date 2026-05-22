package com.librarymanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Pageable;

import com.librarymanagement.dto.CategoryDto;
import com.librarymanagement.service.CategoryService;

import jakarta.validation.Valid;

@Controller
public class CategoryController {
	
	@Autowired
	private CategoryService service;
	
	@GetMapping("/addCateogry")
	public String addCategory(@ModelAttribute CategoryDto aa,Model m) {
		CategoryDto mm=new CategoryDto();
		m.addAttribute("data", mm);
		return "Cateogry/AddCategory";
	}
	
	
	@PostMapping("/addCategorys")
	public String postAddCategory(@Valid @ModelAttribute("data") CategoryDto dd, BindingResult result,Model m) {
		
		if(result.hasErrors()) {
			return "Cateogry/AddCategory";
		}
		m.addAttribute("message", "Added Sucessfully");
		service.addCategory(dd);
		return "Cateogry/AddCategory";
	}
	
	
	@GetMapping("/getCategoryList")
	public String getCategoryList(@RequestParam(name="page", defaultValue="0", required=false) int page,
								  @RequestParam(name="pageSize", defaultValue="5", required=false) int pazeSize,
								  @RequestParam(name="sortField", defaultValue="name") String sortField,
								  @RequestParam(name="sortDir", defaultValue="asc")String sortDir ,Model m) {
		
					Sort sort=sortDir.equalsIgnoreCase("asc") ?
							Sort.by(sortField).ascending():
							Sort.by(sortField).descending();
					
					Pageable pageable=PageRequest.of(page, pazeSize, sort);
		m.addAttribute("data",service.getAllCategory(pageable));
		return "Cateogry/CategoryList";
	}
	
	
	@GetMapping("/deleteCategory")
	public String deleteCategory(@RequestParam("id") Long id) {
		service.deleteCategory(id);
		return "redirect:getCategoryList";
	}
	
	@GetMapping("/editCategory")
	public String editCategory(@RequestParam("id") Long id, Model m) {
		m.addAttribute("data",service.getAllCategoryById(id));
		return "Cateogry/EditCategory";
	}
	
	@PostMapping("/editCategoryForm")
	public String editPostCategory(@ModelAttribute CategoryDto aa) {
		service.updateCategory(aa);
		return "redirect:getCategoryList";
	}
}
