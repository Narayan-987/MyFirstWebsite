package com.example.BookApplication.service;

import com.example.BookApplication.model.Book;
import com.example.BookApplication.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService {
    @Autowired
    BookRepository bookRepository;

    @Transactional
    public Book addBook(Book book) {
      return bookRepository.save(book);
    }

    public Book getBookByName(String name) {
        return bookRepository.findBytitle(name);
    }

    public Book updateBook(Book book) {
      return bookRepository.save(book);
    }

    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }
}
