package com.example.LibraryManagement.controller;


import com.example.LibraryManagement.dto.LoginDTO;
import com.example.LibraryManagement.dto.UserDTO;
import com.example.LibraryManagement.entity.User;
import com.example.LibraryManagement.jwt.JWTService;
import com.example.LibraryManagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {


    @Autowired
    private AuthenticationManager authenticationManager;


    @Autowired
    private UserService userService;

    @Autowired
    private JWTService jwtService;


    @PostMapping("/register")
    public ResponseEntity<User> createUser(@RequestBody UserDTO userDTO){
        return new ResponseEntity<>(userService.createUser(userDTO), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDTO loginDTO){

        Authentication authentication= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getUsername(),loginDTO.getPassword()));

        if(authentication.isAuthenticated()){
            return jwtService.generateToken(loginDTO.getUsername());
        }else{
            return "Login Failed";
        }

    }
}
