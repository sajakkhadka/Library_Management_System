package com.librarymanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.librarymanagement.dto.BorrowDto;
import com.librarymanagement.service.BookService;
import com.librarymanagement.service.BorrowService;
import com.librarymanagement.service.MemberService;

@Controller
public class BorrowController {
	
	@Autowired
	private BookService bookService;
	
	@Autowired
	private MemberService memberService;
	
	@Autowired
	private BorrowService borrowService;
	
	@GetMapping("/borrowBook")
	public String getBorrowBook(Model m) {
		m.addAttribute("bookData", bookService.getAllBook());
		m.addAttribute("memberData", memberService.getMemberList());
		return "Borrow/BorrowBook";
	}
	
	
	@PostMapping("/addBorrowBook")
	public String postBorrowBook(@ModelAttribute BorrowDto aa, Model model) {
		try {
		borrowService.borrowBook(aa);
		return "redirect:borrowBook";
		}
		catch(IllegalStateException e) {
			model.addAttribute("message", "Book is already Borrowed");
			borrowService.borrowBook(aa);
			return "Borrow/BorrowBook";
		}
	}
	
	@GetMapping("/borrowList")
	public String getBorrowList(Model m) {
		m.addAttribute("borrowData",borrowService.getAllBorrowBooks());
		return "Borrow/ViewBorrowedBook";
	}
	
	
	@GetMapping("/returnBook")
	public String getData(@RequestParam("id") Long id ,Model m) {
		m.addAttribute("returnData",borrowService.getBorrowBookById(id));
		return "Borrow/ConfirmReturn";
	}
	
	
	@PostMapping("/postReturnBook")
	public String postReturnBook(@RequestParam("id") Long id, RedirectAttributes m) {
		borrowService.returnBook(id);
		m.addFlashAttribute("message","Book Successfully Returned");
		return "redirect:borrowList";
	}
	
	
	
}
