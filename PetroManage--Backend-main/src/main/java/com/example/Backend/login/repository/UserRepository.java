package com.example.Backend.login.repository;

import com.example.Backend.login.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; // <--- MAKE SURE THIS IMPORT IS HERE

public interface UserRepository extends JpaRepository<User, Long> {
    
    // This tells Spring: "Generate a SQL query to find a user where email matches"
    Optional<User> findByEmail(String email);

}