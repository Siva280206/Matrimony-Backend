package com.matrimony.Config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.matrimony.Model.Admin;
import com.matrimony.Repository.AdminRepo;

@Configuration
public class AdminSeeder {
    @Bean
    CommandLineRunner initAdmin(AdminRepo adminRepo, PasswordEncoder encoder){
        return args ->{
            String email = "admin@gmail.com";
            if(adminRepo.findByEmail(email).isEmpty()){
                Admin admin = new Admin();
                admin.setFullName("Admin");
                admin.setEmail(email);
                admin.setPassword(encoder.encode("admin@123"));
                adminRepo.save(admin);
                System.out.println("Root Admin Created with mail: "+admin.getEmail());
            } 
        };
    }
}
