package com.prem.service;

import java.util.List;

import com.prem.entity.Book;

public interface BookService 
{
	public List<Book> getAllBooks();
	
	public boolean saveBook(Book book);
	
	public void deleteBook(Integer id);
	
	public Book getBookById(Integer bookId);

}
