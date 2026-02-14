package com.nailstudio.api.config;

import com.nailstudio.api.entity.UserAccount;
import com.nailstudio.api.enums.Role;
import com.nailstudio.api.repository.UserAccountRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminUserSeeder {

    @Bean
    CommandLineRunner initAdmin(UserAccountRepo repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByUsername("admin").isEmpty()) {
                UserAccount u = new UserAccount();
                u.setUsername("admin");
                u.setPasswordHash(encoder.encode("admin123"));
                u.setRole(Role.ADMIN);
                u.setPhone("123456789");
                u.setFullName("Payal Patel");
                repo.save(u);
                System.out.println("Created default admin user: admin/admin123");
            }
        };
    }
}
