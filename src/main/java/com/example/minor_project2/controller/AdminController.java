package com.example.minor_project2.controller;

import com.example.minor_project2.dtos.CreateAdminRequest;
import com.example.minor_project2.models.Admin;
import com.example.minor_project2.services.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admins")
public class AdminController {

    @Autowired
    AdminService adminService;

    @PostMapping("")
    public Admin createAdmin(@Valid @RequestBody CreateAdminRequest createAdminRequest) {
//        logger.info("createStudent : request recieved - {}");
        return adminService.createAdmin(createAdminRequest);

    }
}
