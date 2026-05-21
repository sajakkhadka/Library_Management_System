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


import com.librarymanagement.dto.BookDto;
import com.librarymanagement.service.AuthorService;
import com.librarymanagement.service.BookService;
import com.librarymanagement.service.CategoryService;


import jakarta.validation.Valid;

@Controller
public class BookController {
	
	
	@Autowired
	private BookService bookService;
	
	@Autowired
	private AuthorService authorService;
	
	@Autowired
	private CategoryService categoryService;
	

	
	@GetMapping("/addBooks")
	public String addBook(Model m) {
		BookDto b=new BookDto();
		m.addAttribute("data", b);
		m.addAttribute("authorData",authorService.getAllAuthor());
		m.addAttribute("categoryData",categoryService.getAllCategory());
		return "Book/AddBook";
	}
	
	@PostMapping("/addBook")
	public String postAddBooks(@Valid @ModelAttribute("data") BookDto b, BindingResult result,Model m) {
		
		if(result.hasErrors()) {
			 System.out.println(result); // ADD THIS
			return "Book/AddBook";
		}
		
		
		bookService.addBook(b);
		m.addAttribute("message","Added Sucessfully");
		return "Book/AddBook";
	}
	
	@GetMapping("/getBookDetails")
	public String getBookList(@RequestParam(name="page", defaultValue="0", required=false) int page,
							@RequestParam(name="pageSize", defaultValue="5", required=false) int pageSize,
							@RequestParam(name="sortField", defaultValue="title", required=false) String sortField,
							@RequestParam(name="sortDir", defaultValue="asc", required=false) String sortDir,
							Model m){
		
	Sort sort=sortDir.equalsIgnoreCase("asc") ?
			Sort.by(sortField).ascending():
			Sort.by(sortField).descending();
	
	Pageable pageable=PageRequest.of(page, pageSize, sort);
	m.addAttribute("data",bookService.getAllBook(pageable));

return "Book/BookList";




	
							}
}

