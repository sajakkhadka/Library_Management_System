package com.librarymanagement.serviceImp;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.librarymanagement.dto.BorrowDto;
import com.librarymanagement.model.Book;
import com.librarymanagement.model.BorrowBook;
import com.librarymanagement.model.Member;
import com.librarymanagement.repository.BookRepository;
import com.librarymanagement.repository.BorrowRepository;
import com.librarymanagement.repository.MemberRepository;
import com.librarymanagement.service.BorrowService;

@Service
public class BorrowServiceImp implements BorrowService{
	
	@Autowired
	private BorrowRepository borrowRepo;
	
	@Autowired
	private BookRepository bookRepo;
	
	@Autowired
	private MemberRepository memberRepo;
	
	
	
	
	
	

	@Override
	public void borrowBook(BorrowDto aa) {
		// TODO Auto-generated method stub
		
		Book books=bookRepo.findById(aa.getBookId()).orElseThrow(() -> new RuntimeException("Book not found"));
		
		Member members=memberRepo.findById(aa.getMemberId()).orElseThrow(()-> new RuntimeException("Member not found"));	
		
		boolean alreadyBorrowed=borrowRepo.existsByBooksAndStatus(books, "BORROWED");
			if(alreadyBorrowed) {
				 throw new IllegalStateException("This book is already borrowed and not yet returned.");
			}
			
			BorrowBook record=new BorrowBook();
			record.setBooks(books);
			record.setMembers(members);
			record.setBorrowDate(LocalDate.now());
			record.setReturnDate(null);
			record.setDueDate(LocalDate.now().plusDays(14));
			record.setReturnDate(null);
			record.setFine(null);
			record.setStatus("BORROWED");
			
			borrowRepo.save(record);	
			
		}

	

	@Override
	public void returnBook(Long borrowBookId) {
		// TODO Auto-generated method stub
		BorrowBook record = borrowRepo.findById(borrowBookId)
		        .orElseThrow(() -> new RuntimeException("Borrow record not found"));

		    LocalDate returnDate = LocalDate.now();
		    record.setReturnDate(returnDate);

		    long daysLate = ChronoUnit.DAYS.between(record.getDueDate(), returnDate);

		    if (daysLate > 0) {
		        record.setFine(daysLate * 5.0);
		    } else {
		        record.setFine(0.0);
		    }

		    record.setStatus("RETURNED"); // ✅ FIX (important)

		    borrowRepo.save(record);
		
	}

	@Override
	public List<BorrowDto> getAllBorrowBooks() {
		// TODO Auto-generated method stub
		List<BorrowBook> aa=borrowRepo.findAll();
		List<BorrowDto> aq=aa.stream()
						.map(borrowBook -> {
							BorrowDto dto=new BorrowDto();
							dto.setId(borrowBook.getId());
							dto.setBookTitle(borrowBook.getBooks().getTitle());
							dto.setMemberName(borrowBook.getMembers().getFirstName() + " " + borrowBook.getMembers().getLastName());
							dto.setBorrowDate(borrowBook.getBorrowDate());
							dto.setDueDate(borrowBook.getDueDate());
							dto.setStatus(borrowBook.getStatus());
						
							return dto;
						}).toList();
	return aq;
	
	

}



	@Override
	public BorrowDto getBorrowBookById(Long id) {
		// TODO Auto-generated method stub
		
		BorrowBook aa=borrowRepo.findById(id).get();
		BorrowDto aq=new BorrowDto();
		aq.setId(aa.getId());
		aq.setBookTitle(aa.getBooks().getTitle());
		aq.setMemberName(aa.getMembers().getFirstName() + " " + aa.getMembers().getLastName());
		aq.setBorrowDate(aa.getBorrowDate());
		LocalDate returnDate=LocalDate.now();
		aq.setDueDate(aa.getDueDate());
		long daysLate=ChronoUnit.DAYS.between(aq.getDueDate(), returnDate);
		if(daysLate >0) {
			aq.setFine(daysLate*5.0);
		}
		else {
			aq.setFine(0.0);
		}
		

		return aq;
	}



	@Override
	public void deleteBook(Long id) {
		// TODO Auto-generated method stub
		borrowRepo.deleteById(id);
	}



}
