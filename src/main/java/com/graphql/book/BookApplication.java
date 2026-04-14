package com.graphql.book;

import com.graphql.book.entity.Book;
import com.graphql.book.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookApplication implements CommandLineRunner {

	@Autowired
	private BookService bookService;

	public static void main(String[] args) {
		SpringApplication.run(BookApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Book b1 = new Book();
		b1.setTitle("Hello");
		b1.setDesc("Fun");
		b1.setAuthor("ABC");
		b1.setPrice(100);
		b1.setPages(1);

		Book b2 = new Book();
		b2.setTitle("Hi");
		b2.setDesc("No Fun");
		b2.setAuthor("XYZ");
		b2.setPrice(10);
		b2.setPages(100);

		Book b3 = new Book();
		b3.setTitle("Bye");
		b3.setDesc("Pain");
		b3.setAuthor("POQ");
		b3.setPrice(1000);
		b3.setPages(1000000);

		this.bookService.create(b1);
		this.bookService.create(b2);
		this.bookService.create(b3);


	}
}
