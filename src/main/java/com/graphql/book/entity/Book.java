package com.graphql.book.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.graphql.data.federation.EntityMapping;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    private String desc;
    private String author;
    private double price;
    private int  pages;

}
