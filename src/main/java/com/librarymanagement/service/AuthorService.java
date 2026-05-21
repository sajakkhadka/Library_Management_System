package com.librarymanagement.service;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.librarymanagement.dto.AuthorDto;


public interface AuthorService {
	void addAuthor(AuthorDto a);
	void deleteAuthor(Long id);
	void updateAuthor(AuthorDto a);
	Page<AuthorDto> getAllAuthor(Pageable page);
	List<AuthorDto> getAllAuthor();
	AuthorDto getAuthorById(Long id);

}
