package com.example.demo.librarymanagement.service;


import com.example.demo.librarymanagement.dto.BookRequest;
import com.example.demo.librarymanagement.model.data.Book;
import com.example.demo.librarymanagement.repository.BookRepositoty;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {
    private final BookRepositoty bookRepositoty;

    public BookService(BookRepositoty bookRepositoty){
        this.bookRepositoty=bookRepositoty;
    }

    public List<Book> getAllBooks(String category,String search){
        if(search !=null && !category.isBlank()){
            return bookRepositoty.findBycategoryIgnoreCase(category);
        }
        if(search!=null && search.isBlank()){
            return bookRepositoty.findByTitleContainingIgnoreCaseOrAuthorContaininIgnoreCase(search,search);
        }
        return bookRepositoty.findAll();
    }
    public Book getBookById(Long id){
        return bookRepositoty.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Book not found with id : "+id));
    }

    public Book createBook(BookRequest req){
        Book book = new Book(
                req.title().trim(),
                req.author().trim(),
                req.isbn().trim(),
                req.category().trim(),
                req.ceateAt(),
                req.stock()
        );
        return bookRepositoty.save(book);
    }

    @Transactional
    public Book borrowBook(Long id){
        Book book = getBookById(id);
        if(book.getStock()<=0){
            throw  new IllegalStateException("No stock available");
        }
        book.setStock(book.getStock()-1);
        return bookRepositoty.save(book);
    }
    @Transactional
    public Book returnBook(Long id){
        Book book = getBookById(id);
        book.setStock((book.getStock()+1));
        return bookRepositoty.save((book));
    }

}
