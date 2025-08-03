package com.prem.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prem.entity.Book;

public interface BookRepo extends JpaRepository<Book, Integer>
{

}
