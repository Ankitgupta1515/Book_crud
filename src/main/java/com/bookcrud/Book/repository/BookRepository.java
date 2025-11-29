package com.bookcrud.Book.repository;

import com.bookcrud.Book.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;


public interface BookRepository extends JpaRepository<BookEntity,Integer>
{
    // Custom method

    List<BookEntity> findByAuthor(String author);
}
