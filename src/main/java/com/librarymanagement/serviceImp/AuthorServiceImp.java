package com.librarymanagement.serviceImp;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.librarymanagement.dto.AuthorDto;
import com.librarymanagement.model.Author;
import com.librarymanagement.repository.AuthorRepository;
import com.librarymanagement.service.AuthorService;


@Service
public class AuthorServiceImp implements AuthorService{
	
	@Autowired
	private ModelMapper mapper;

	@Autowired
	private AuthorRepository authorRepo;
	
	@Override
	public void addAuthor(AuthorDto a) {
		// TODO Auto-generated method stub
		Author authors=mapper.map(a, Author.class);
		authorRepo.save(authors);
	}

	@Override
	public void deleteAuthor(Long id) {
		// TODO Auto-generated method stub
		authorRepo.deleteById(id);
	}

	@Override
	public void updateAuthor(AuthorDto a) {
		// TODO Auto-generated method stub
		Author authorr=mapper.map(a, Author.class);
		authorRepo.save(authorr);
		
	}

	@Override
	public Page<AuthorDto> getAllAuthor(Pageable pageable) {
		// TODO Auto-generated method stub
		Page<Author> mm=authorRepo.findAll(pageable);
		Page<AuthorDto> aq=mm
					.map(author-> mapper.map(author, AuthorDto.class));
					
		return aq;
	}
	

	
	@Override
	public AuthorDto getAuthorById(Long id) {
		// TODO Auto-generated method stub
		Author aa=authorRepo.findById(id).get();
		AuthorDto authorResponse=mapper.map(aa, AuthorDto.class);
		return authorResponse;
	}

	@Override
	public List<AuthorDto> getAllAuthor() {
		// TODO Auto-generated method stub
		
		List<Author> au=authorRepo.findAll();
		List<AuthorDto> aum=au.stream()
							.map(author->mapper.map(author, AuthorDto.class)).toList();
		return aum;
	}
	
	


}
