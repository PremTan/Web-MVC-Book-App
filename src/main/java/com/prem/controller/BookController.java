package com.prem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.prem.entity.Book;
import com.prem.service.BookService;

@Controller
public class BookController 
{
	@Autowired
	private BookService service;
	
	@GetMapping("/books")
	public ModelAndView getBooks()
	{
		ModelAndView mav = new ModelAndView();
		
		List<Book> allBooks = service.getAllBooks();
		
		mav.addObject("books", allBooks);
		
		mav.setViewName("bookView");
		
		return mav;
	}
	
	@GetMapping("/index")
	public ModelAndView addBook()
	{
		ModelAndView mav = new ModelAndView();
		
		// sending empty object for form binding
		mav.addObject("book", new Book());
		
		mav.setViewName("index");
		
		return mav;
	}
	
	@PostMapping("/save")
	public ModelAndView saveBook(Book book)
	{
		ModelAndView mav = new ModelAndView();
		
		boolean saveBook = service.saveBook(book);
		if(saveBook)
		{
			mav.addObject("succMsg", "Book saved");
		}
		else
		{
			mav.addObject("errMsg", "failed to save");
		}
		
		mav.setViewName("index");
		
		return mav;
	}
	
	@GetMapping("/delete")
	public ModelAndView deleteBook(@RequestParam("book_id") Integer id)
	{
		service.deleteBook(id);
		
		ModelAndView mav = new ModelAndView();
		
		List<Book> allBooks = service.getAllBooks();
		
		mav.addObject("books", allBooks);
		
		mav.setViewName("bookView");
		
		
		return mav;
	}
	
	@GetMapping("/edit")
	public ModelAndView editBook(@RequestParam("book_id") Integer id)
	{
		Book bookObj = service.getBookById(id);
		
		ModelAndView mav = new ModelAndView();
		
		mav.addObject("book", bookObj);
		mav.setViewName("index");
		
		return mav;
	}
}
