package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;


import java.time.LocalDate;

@Entity
@Table(name = "books")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "书名不能为空")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "分类不能为空")
    @Column(nullable = false)
    private String category;

    @NotBlank(message = "作者不能为空")
    @Column(nullable = false)
    private String author;

    @NotNull(message = "出版日期不能为空")
    @PastOrPresent(message = "出版日期不能是未来日期")
    @Column(nullable = false)
    private LocalDate publicationDate;

    @NotBlank(message = "ISBN编码不能为空")
    @Column(nullable = false, unique = true)
    private String isbn;

    public Book() {
    }

    public Book(Long id, String title, String category, String author, LocalDate publicationDate, String isbn) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.author = author;
        this.publicationDate = publicationDate;
        this.isbn = isbn;
    }
}
