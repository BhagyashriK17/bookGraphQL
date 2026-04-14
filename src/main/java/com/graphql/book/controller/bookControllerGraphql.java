package com.graphql.book.controller;


import com.graphql.book.service.BookServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import com.graphql.book.entity.Book;

import java.util.List;

@Controller
public class bookControllerGraphql {

    @Autowired
    private BookServiceImp service;


    @MutationMapping("createBook")
    public Book create(@Argument Book book){
        return this.service.create(book);
    }

    @QueryMapping("allBooks")
    public List<Book> getAll(){
        return this.service.getAll();
    }

    @QueryMapping("getBook")
    public Book get(@Argument("bookId") int bookId){
        return this.service.get(bookId);
    }
}
