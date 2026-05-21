package com.librarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.librarymanagement.model.Category;

public interface CategoryRepository extends JpaRepository<Category,Long>{

}
