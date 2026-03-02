package com.example.LibraryManagement.service;


import com.example.LibraryManagement.dto.UserDTO;
import com.example.LibraryManagement.entity.Role;
import com.example.LibraryManagement.entity.User;
import com.example.LibraryManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleService roleService;

    BCryptPasswordEncoder encoder= new BCryptPasswordEncoder(12);

    public User createUser(UserDTO userDTO) {

        User user= userRepository.findByUsername(userDTO.getUsername());

        if(user!=null) throw new RuntimeException("User already exist ");

        user= new User();
        Role role= roleService.findORCreate("USER");
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.getRoles().add(role);
        user.setPassword(encoder.encode(userDTO.getPassword()));

        return userRepository.save(user);

    }


    public User createAdmin(Long id) {
        User user= userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));

        Role role= roleService.findORCreate("ADMIN");
        user.getRoles().add(role);
        userRepository.save(user);
        return user;
    }
}
