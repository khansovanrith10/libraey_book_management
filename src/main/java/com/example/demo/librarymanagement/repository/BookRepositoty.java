package com.example.demo.librarymanagement.repository;

import com.example.demo.librarymanagement.model.data.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepositoty extends JpaRepository<Book,Long> {
    List<Book> findBycategoryIgnoreCase(String category);
    List<Book> findByTitleContainingIgnoreCaseOrAuthorContaininIgnoreCase(String title,String author);
}
