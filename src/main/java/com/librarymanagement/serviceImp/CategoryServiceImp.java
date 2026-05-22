package com.librarymanagement.serviceImp;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.librarymanagement.dto.CategoryDto;
import com.librarymanagement.model.Category;
import com.librarymanagement.repository.CategoryRepository;
import com.librarymanagement.service.CategoryService;

@Service
public class CategoryServiceImp  implements CategoryService{
	
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired 
	private CategoryRepository categoryRepo;

	@Override
	public void addCategory(CategoryDto c) {
		// TODO Auto-generated method stub
		Category aa=mapper.map(c, Category.class);
		categoryRepo.save(aa);
	}

	@Override
	public void deleteCategory(long id) {
		// TODO Auto-generated method stub
		categoryRepo.deleteById(id);
	}

	@Override
	public void updateCategory(CategoryDto c) {
		// TODO Auto-generated method stub
		Category mm=mapper.map(c, Category.class);
		categoryRepo.save(mm);
		
	}

	@Override
	public List<CategoryDto> getAllCategory() {
		// TODO Auto-generated method stub
		List<Category> aa=categoryRepo.findAll();
		List<CategoryDto> mm=aa.stream()	
							.map(category->mapper.map(category, CategoryDto.class)).toList();
		return mm;
	}

	@Override
	public Page<CategoryDto> getAllCategory(Pageable pagination) {
		
		Page<Category> aa=categoryRepo.findAll(pagination);
		Page<CategoryDto> mm=aa.
							map(category->mapper.map(category, CategoryDto.class));
		// TODO Auto-generated method stub
		return mm;
	}

	@Override
	public CategoryDto getAllCategoryById(Long id) {
		// TODO Auto-generated method stub
		Category aa=categoryRepo.findById(id).orElseThrow();
		CategoryDto aq=mapper.map(aa, CategoryDto.class);
		return aq;
	}
	
	
	

}
