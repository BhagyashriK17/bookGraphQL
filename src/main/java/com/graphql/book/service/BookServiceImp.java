package com.graphql.book.service;

import com.graphql.book.entity.Book;
import com.graphql.book.repository.bookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImp implements BookService{


    private bookRepository bookRepository;

    @Autowired
    public BookServiceImp(bookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book create(Book book) {
        return this.bookRepository.save(book);
    }

    @Override
    public List<Book> getAll() {
        return this.bookRepository.findAll();
    }

    @Override
    public Book get(int bookId) {
        return this.bookRepository.findById(bookId).orElseThrow(()->new RuntimeException("Boo is not available!!"));
    }
}
