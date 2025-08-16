package com.example.minor_project2.services;

import com.example.minor_project2.dtos.CreateAdminRequest;
import com.example.minor_project2.models.Admin;
import com.example.minor_project2.models.User;
import com.example.minor_project2.repositories.AdminRepository;
import com.example.minor_project2.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    AdminRepository adminRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    UserService userService;
    @Autowired
    UserRepository userRepository;


    public Admin createAdmin(CreateAdminRequest createAdminRequest){
        Admin admin = createAdminRequest.convertTo();
        admin =this.adminRepository.save(admin);

        User user =new User();
        user.setUsername(createAdminRequest.getUsername());
        user.setPassword(passwordEncoder.encode(createAdminRequest.getPassword()));
        user.setAuthorities("admin");
        user.setSourceEntityId(admin.getId());
        userRepository.save(user);
        return admin;

    }
}
