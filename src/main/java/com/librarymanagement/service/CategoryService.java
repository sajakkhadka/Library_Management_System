package com.librarymanagement.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.librarymanagement.dto.CategoryDto;

public interface CategoryService {
	
	void addCategory(CategoryDto c);
	void deleteCategory(long id);
	void updateCategory(CategoryDto c);
	List<CategoryDto> getAllCategory();
	Page<CategoryDto> getAllCategory(Pageable pagination);
	CategoryDto getAllCategoryById(Long id);
	

}
