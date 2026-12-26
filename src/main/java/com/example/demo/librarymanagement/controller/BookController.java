package com.example.demo.librarymanagement.controller;


import com.example.demo.librarymanagement.dto.BookRequest;
import com.example.demo.librarymanagement.model.data.Book;
import com.example.demo.librarymanagement.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService=bookService;
    }
    @GetMapping
    public List<Book> listBook(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search
    ){
        return bookService.getAllBooks(category,search);
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable long id){
        return bookService.getBookById(id);
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@Validated @RequestBody BookRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookService.createBook(request));
    }
    @PostMapping("/{id}/return")
    public Book returnCopy(@PathVariable Long id){
        return bookService.returnBook(id);
    }
}
