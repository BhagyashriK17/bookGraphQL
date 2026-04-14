package com.graphql.book.service;

import com.graphql.book.entity.Book;

import java.util.List;

public interface BookService {

    Book create(Book book);
    List<Book> getAll();
    Book get(int bookId);



}
