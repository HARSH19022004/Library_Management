package com.example.minor_project2.bootstrap;

import com.example.minor_project2.models.Admin;
import com.example.minor_project2.models.User;
import com.example.minor_project2.repositories.AdminRepository;
import com.example.minor_project2.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

    @Autowired
    private final AdminRepository adminRepository;

    @Autowired
    private final UserRepository userRepository;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    @Value("${admin.password}")
    private String ADMIN_PASSWORD;

    @Override
    public void run(String... args) throws Exception {

        // ✅ Check if admin username already exists
        boolean adminExists = userRepository.findByUsername("admin").isPresent();

        if (adminExists) {
            System.out.println("✅ Admin user already exists. Skipping creation.");
            return;
        }

        // ✅ Create Admin entity
        Admin admin = new Admin();
        admin.setName("default-admin");
        admin = adminRepository.save(admin);

        // ✅ Create corresponding User record for authentication
        User user = new User();
        user.setUsername("admin");
        user.setPassword(passwordEncoder.encode(ADMIN_PASSWORD)); // set from application.properties
        user.setAuthorities("ADMIN"); // colon separated if more roles
        user.setSourceEntityId(admin.getId());
        userRepository.save(user);

        System.out.println("🎯 Default admin created with username 'admin'");
    }
}
