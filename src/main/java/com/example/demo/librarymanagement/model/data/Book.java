package com.example.demo.librarymanagement.model.data;


import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "blt_book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @Column(name = "title", nullable = false)
    private String title;
    @Column(name = "author",nullable = false)
    private String author;
    @Column(name="isbn",nullable = false)
    private String isbn;
    @Column(name="category",nullable = false)
    private String category;
    @Column(name="createAt",nullable = false)
    private Date createAt ;
    @Column(name="stock",nullable = false)
    private Integer stock;

    public Book(String trim, String trimmed, String s, String string, Date date, Integer stock){

    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Date getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Date createAt) {
        this.createAt = createAt;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
