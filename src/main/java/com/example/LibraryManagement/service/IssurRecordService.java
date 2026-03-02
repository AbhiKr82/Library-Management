package com.example.LibraryManagement.service;


import com.example.LibraryManagement.entity.Book;
import com.example.LibraryManagement.entity.IssueRecord;
import com.example.LibraryManagement.entity.User;
import com.example.LibraryManagement.repository.BookRepository;
import com.example.LibraryManagement.repository.IssueRecordRepository;
import com.example.LibraryManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
public class IssurRecordService {

    @Autowired
    private IssueRecordRepository issueRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    public IssueRecord issueBook(Long bookId) {

        Book book= bookRepository.findById(bookId)
                .orElseThrow(()->new RuntimeException("Book not Found"));


        if(book.getQuantity()<=0 || !book.getAvailable() ) throw new RuntimeException("Book is not available");


        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userRepository.findByUsername(username);
        if(user==null) throw new RuntimeException("User Not found");



        IssueRecord issueRecord= new IssueRecord();
        issueRecord.setIssueDate(LocalDate.now());
        issueRecord.setDueDate(LocalDate.now().plusDays(14));
        issueRecord.setReturned(false);
        issueRecord.setBook(book);
        issueRecord.setUser(user);


        book.setQuantity(book.getQuantity()-1);
        if(book.getQuantity()==0) {
            book.setAvailable(false);
        }

        bookRepository.save(book);
        issueRecordRepository.save(issueRecord);

        return issueRecord;



    }

    public IssueRecord returnBook(Long issueRecordId) {

        IssueRecord issueRecord= issueRecordRepository.findById(issueRecordId)
                .orElseThrow(()-> new RuntimeException("Issue Record Not Found"));

        if(issueRecord.getReturned()) {
            throw new RuntimeException("Book already Returned");
        }

        Book book= issueRecord.getBook();

        book.setQuantity(book.getQuantity()+1);
        book.setAvailable(true);

        bookRepository.save(book);

        issueRecord.setReturnDate(LocalDate.now());
        issueRecord.setReturned(true);


        issueRecordRepository.save(issueRecord);

        return issueRecord;


    }


}
