package com.example.BookApplication.repository;

import com.example.BookApplication.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {
    public Book findBytitle(String title);
}
