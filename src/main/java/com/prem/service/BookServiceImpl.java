package com.prem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prem.entity.Book;
import com.prem.repo.BookRepo;

@Service
public class BookServiceImpl implements BookService
{
	@Autowired
	private BookRepo bookRepo;
	
	@Override
	public List<Book> getAllBooks()
	{
		return bookRepo.findAll();
	}

	@Override
	public boolean saveBook(Book book) 
	{
		Book save = bookRepo.save(book);
		
		return save.getBook_id() != null;
	}

	@Override
	public void deleteBook(Integer id) 
	{
		bookRepo.deleteById(id);
	}

	@Override
	public Book getBookById(Integer bookId) 
	{
		Optional<Book> findById = bookRepo.findById(bookId);	
		if(findById.isPresent())
		{
			return findById.get();
		}
		return null;
	}

}
