package com.bookcrud.Book.controller;

import com.bookcrud.Book.entity.BookEntity;
import com.bookcrud.Book.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

   /* @Autowired
    private BookService bookService;*/

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookEntity> getAllBooks()
    {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookEntity getBookById(@PathVariable Integer id)
    {
        return bookService.getBookById(id);

      }
    @PostMapping
    public BookEntity createBook(@RequestBody BookEntity book)

    {
        return  bookService.createBook(book);
      }

    @PutMapping("/{id}")
    public BookEntity updateBook(@PathVariable Integer id, @RequestBody BookEntity book)

    {
        return bookService.updateBook(id, book);

      }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Integer id)
    {
        bookService.deleteBook(id);

      }
}
