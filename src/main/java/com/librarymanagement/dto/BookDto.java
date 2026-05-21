package com.librarymanagement.dto;

import java.util.List;



import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;

public class BookDto {
	
private Long id;
@NotBlank(message="Title is required")
private String title;
@NotBlank(message="Isbn is required")
private String isbn;
@NotBlank(message="Description is required")
@Column(columnDefinition="TEXT")
private String description;

private int publishYear;
private String coverImage;


private List<Long> authorId;

private List<Long> categoryId;

private List<AuthorDto> authors;

private List<CategoryDto> categorys;

public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public String getIsbn() {
	return isbn;
}
public void setIsbn(String isbn) {
	this.isbn = isbn;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public int getPublishYear() {
	return publishYear;
}
public void setPublishYear(int publishYear) {
	this.publishYear = publishYear;
}
public String getCoverImage() {
	return coverImage;
}
public void setCoverImage(String coverImage) {
	this.coverImage = coverImage;
}


public List<Long> getAuthorId() {
	return authorId;
}
public void setAuthorId(List<Long> authorId) {
	this.authorId = authorId;
}
public List<Long> getCategoryId() {
	return categoryId;
}
public void setCategoryId(List<Long> categoryId) {
	this.categoryId = categoryId;
}
public List<AuthorDto> getAuthors() {
	return authors;
}
public void setAuthors(List<AuthorDto> authors) {
	this.authors = authors;
}
public List<CategoryDto> getCategorys() {
	return categorys;
}
public void setCategorys(List<CategoryDto> categorys) {
	this.categorys = categorys;
}





}
