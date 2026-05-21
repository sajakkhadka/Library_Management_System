package com.librarymanagement.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.librarymanagement.model.Book;
import com.librarymanagement.model.BorrowBook;

public interface BorrowRepository extends JpaRepository<BorrowBook,Long>{
	
	boolean existsByBooksAndStatus(Book books, String status);
	
	Optional<BorrowBook> findByBooksAndStatus(Book books,String status);
	
	@Query("SELECT  b from BorrowBook b WHERE b.status='BORROWED' AND b.dueDate=: date")
	List<BorrowBook> findBookOnDue(LocalDate date);
	
	
	
}
