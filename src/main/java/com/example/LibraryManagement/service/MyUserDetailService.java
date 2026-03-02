package com.example.LibraryManagement.service;


import com.example.LibraryManagement.entity.MyUserDetails;
import com.example.LibraryManagement.entity.User;
import com.example.LibraryManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService  implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user= userRepository.findByUsername(username);
        if (user==null) {
            throw new UsernameNotFoundException("User Not found");
        }
        return new MyUserDetails(user);
    }

}
