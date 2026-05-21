package com.librarymanagement.service;

import java.util.List;

import com.librarymanagement.dto.BorrowDto;

public interface BorrowService {
	
	void borrowBook(BorrowDto aa);
	void returnBook(Long borrowBookId);
	void deleteBook(Long id);
	List<BorrowDto> getAllBorrowBooks();
	BorrowDto getBorrowBookById(Long id);
	

}
