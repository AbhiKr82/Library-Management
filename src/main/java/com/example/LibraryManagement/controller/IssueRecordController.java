package com.example.LibraryManagement.controller;


import com.example.LibraryManagement.entity.IssueRecord;
import com.example.LibraryManagement.service.IssurRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/issuerecords")
public class IssueRecordController {

    @Autowired
    private IssurRecordService issurRecordService;

    @PostMapping("issuebook/{bookId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<IssueRecord> issueBook(@PathVariable Long bookId){
        return new ResponseEntity<>(issurRecordService.issueBook(bookId), HttpStatus.CREATED);
    }

    @PostMapping("returnbook/{issueRecordId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<IssueRecord> returnBook(@PathVariable Long issueRecordId){
        return new ResponseEntity<>(issurRecordService.returnBook(issueRecordId),HttpStatus.OK);
    }




}


