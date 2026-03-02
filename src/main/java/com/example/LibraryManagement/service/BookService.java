package com.example.LibraryManagement.service;


import com.example.LibraryManagement.dto.BookDTO;
import com.example.LibraryManagement.entity.Book;
import com.example.LibraryManagement.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;


    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(()-> new RuntimeException("No Book Found With given id :- "+id));
        return book;
    }

    public Book addBook(BookDTO bookDTO) {

        Book book= new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setIsbn(bookDTO.getIsbn());
        book.setQuantity(bookDTO.getQuantity());
        book.setAvailable(bookDTO.getAvailable());
        bookRepository.save(book);

        return book;
    }

    public Book updateBook(Long id, BookDTO bookDTO) {
        Book book = bookRepository.findById(id).orElseThrow(()-> new RuntimeException("No Book Found With given id :- "+id));
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setIsbn(bookDTO.getIsbn());
        book.setQuantity(bookDTO.getQuantity());
        book.setAvailable(bookDTO.getAvailable());

        bookRepository.save(book);
        return book;


    }

    public String deleteBook(Long id) {
        bookRepository.deleteById(id);
        return "book Deleted";
    }
}
