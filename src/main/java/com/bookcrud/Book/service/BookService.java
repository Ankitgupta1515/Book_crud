package com.bookcrud.Book.service;

import com.bookcrud.Book.entity.BookEntity;
import com.bookcrud.Book.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookService {

   /* @Autowired
    private BookRepository bookRepository;*/

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }


    public List<BookEntity> getAllBooks()
    {
        return bookRepository.findAll();
    }


     public BookEntity getBookById(Integer id)
   {
    return bookRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Book not found with id: " + id));


    }

    public BookEntity createBook(BookEntity book){
        return bookRepository.save(book);
    }


    public BookEntity updateBook(Integer id, BookEntity updatedBook) {

        	BookEntity book = getBookById(id);

        	book.setTitle(updatedBook.getTitle());
        	book.setAuthor(updatedBook.getAuthor());

        return bookRepository.save(book);
    }

    public void deleteBook(Integer id)
    {
        bookRepository.deleteById(id);
    }


}
