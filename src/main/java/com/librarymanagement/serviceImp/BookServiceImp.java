package com.librarymanagement.serviceImp;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.librarymanagement.dto.AuthorDto;
import com.librarymanagement.dto.BookDto;
import com.librarymanagement.dto.CategoryDto;
import com.librarymanagement.model.Book;

import com.librarymanagement.repository.BookRepository;

import com.librarymanagement.service.BookService;

@Service
public class BookServiceImp implements BookService{
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private BookRepository bookRepo;
	
	

	@Override
	public void addBook(BookDto b) {
		// TODO Auto-generated method stub
		Book ba=mapper.map(b, Book.class);
	

	
		bookRepo.save(ba);
		
	}

	@Override
	public void deleteBook(Long id) {
		// TODO Auto-generated method stub
		bookRepo.deleteById(id);
	}
		

	@Override
	public void updateBook(BookDto b) {
		// TODO Auto-generated method stub
		Book bo=mapper.map(b, Book.class);
		bookRepo.save(bo);
	}

	@Override
	public List<BookDto> getAllBook() {
		// TODO Auto-generated method stub
		List<Book> bv=bookRepo.findAll();
		List<BookDto> bn=bv.stream()
						.map(book->mapper.map(book,BookDto.class)).toList();
		return bn;
		
		
	}

	@Override
	public BookDto getAuthorById(Long id) {
		// TODO Auto-generated method stub
		Book mm=bookRepo.findById(id).get();
		BookDto rr=mapper.map(mm, BookDto.class);
		return rr;
	}

	@Override
	public Page<BookDto> getAllBook(Pageable pageable) {

	    Page<Book> aa = bookRepo.findAll(pageable);

	    Page<BookDto> mm = aa.map(book -> {

	        // basic mapping
	        BookDto dto = mapper.map(book, BookDto.class);

	        
	        dto.setAuthors(
	            book.getAuthors()
	                .stream()
	                .map(a -> mapper.map(a, AuthorDto.class))
	                .toList()
	        );

	       
	        dto.setCategorys(
	            book.getCatogeries()
	                .stream()
	                .map(c -> mapper.map(c, CategoryDto.class))
	                .toList()
	        );

	        return dto;
	    });

	    return mm;
	}
	
	
	//Page<Book> aa=bookRepo.findAll(pageable);
	//Page<BookDto> mm=aa.
		//		map(book->mapper.map(book,BookDto.class));
	
	

}
