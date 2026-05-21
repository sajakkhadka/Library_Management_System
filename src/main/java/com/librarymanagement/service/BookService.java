package com.librarymanagement.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.librarymanagement.dto.BookDto;


public interface BookService {
	void addBook(BookDto b);
	void deleteBook(Long id);
	void updateBook(BookDto b);
	List<BookDto> getAllBook();
	BookDto getAuthorById(Long id);
	Page<BookDto> getAllBook(Pageable pageable);

}
