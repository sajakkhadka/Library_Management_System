package com.librarymanagement.serviceImp;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.librarymanagement.model.BorrowBook;
import com.librarymanagement.repository.BorrowRepository;
import com.librarymanagement.utils.MailUtils;

@Service
public class ReminderService {
	
	@Autowired
	private BorrowRepository borrowRepo;
	
	@Autowired
	private MailUtils javaMail;
	
	public void sendEmail() {
	
	LocalDate target=LocalDate.now().plusDays(2);
	
	List<BorrowBook> list=borrowRepo.findBookOnDue(target);
	
	for(BorrowBook b: list) {
		String email=b.getMembers().getEmail();
		String subject=b.getBooks().getTitle()+ "is due";
		String text="Please return within 2 days or else you will be fined  Rs 5.00 as your due date is"+b.getDueDate();
		
		javaMail.sendEmail(email, subject, text);
		
	}
	}
}
