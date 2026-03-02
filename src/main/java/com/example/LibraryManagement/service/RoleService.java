package com.example.LibraryManagement.service;


import com.example.LibraryManagement.entity.Role;
import com.example.LibraryManagement.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleService {


    @Autowired
    private RoleRepository roleRepository;


    public Role findORCreate(String name) {

        Role role = roleRepository.findByName(name);
        if (role != null) {
            return role;
        } else {
            role = new Role();
            role.setName(name);
            roleRepository.save(role);
            return role;
        }
    }
}
