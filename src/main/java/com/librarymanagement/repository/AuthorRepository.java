package com.librarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.librarymanagement.model.Author;

public interface AuthorRepository extends JpaRepository<Author,Long>{

}
