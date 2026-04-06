package com.example.BookApplication.controller;

import com.example.BookApplication.model.Book;
import com.example.BookApplication.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book/v1")
public class BookController {

    private  final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book){
      Book saveBook =  bookService.addBook(book);
      return ResponseEntity.ok(saveBook);
    }

    @GetMapping("/getBook/{name}")
    public ResponseEntity<Book> getBookByName(@PathVariable("name") String name){
      final Book bookByName =  bookService.getBookByName(name);
      return ResponseEntity.ok(bookByName);
    }

    @PutMapping ("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book){
        final Book upadtedBook =  bookService.updateBook(book);
        return ResponseEntity.ok(upadtedBook);
    }

    @DeleteMapping ("/deleteBook/{id}")
    public ResponseEntity<Book> deleteBook(@PathVariable Integer id){
         bookService.deleteBook(id);
        return ResponseEntity.ok().build();
    }
}
