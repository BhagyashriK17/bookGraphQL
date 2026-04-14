//package com.graphql.book.controller;
//
//
//import com.graphql.book.service.BookServiceImp;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import com.graphql.book.entity.Book;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/books")
//public class bookController {
//
//    @Autowired
//    private BookServiceImp service;
//
//    @PostMapping
//    public Book create(@RequestBody Book book){
//        return this.service.create(book);
//    }
//
//    @GetMapping
//    public List<Book> getAll(){
//        return this.service.getAll();
//    }
//
//    @GetMapping("/{bookId}")
//    public Book get(@PathVariable int bookId){
//        return this.service.get(bookId);
//    }
//}
