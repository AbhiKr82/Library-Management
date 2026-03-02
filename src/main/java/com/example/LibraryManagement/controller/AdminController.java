package com.example.LibraryManagement.controller;


import com.example.LibraryManagement.entity.User;
import com.example.LibraryManagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {


    @Autowired
    private UserService userService;

    @PostMapping("/create/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<User> createAdmin(@PathVariable Long id){
        return new ResponseEntity<>(userService.createAdmin(id), HttpStatus.ACCEPTED);
    }
}
