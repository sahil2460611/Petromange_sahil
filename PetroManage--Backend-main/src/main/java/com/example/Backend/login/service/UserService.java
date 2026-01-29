// package com.example.Backend.login.service;

// import java.time.Duration;
// import java.time.LocalDateTime;
// import java.util.Optional;
// import java.util.Random;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.example.Backend.login.dto.LoginRequest;
// import com.example.Backend.login.dto.RegisterRequest;
// import com.example.Backend.login.entity.User;
// import com.example.Backend.login.repository.UserRepository;
// import com.example.Backend.login.util.EmailUtil;

// @Service
// public class UserService {

//     @Autowired
//     private UserRepository userRepository;

//     @Autowired
//     private EmailUtil emailUtil;

//     // 1. REGISTER
//     public String register(RegisterRequest request) {
//         Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
//         if (existingUser.isPresent()) {
//             throw new RuntimeException("Email already in use");
//         }
        
//         User user = new User();
//         user.setName(request.getName());
//         user.setEmail(request.getEmail());
//         user.setPassword(request.getPassword());
//         user.setRole(request.getRole());

//         userRepository.save(user);
//         return "User registered successfully";
//     }

//     // 2. LOGIN (SAFE VERSION)
//     public User login(LoginRequest request) {
//         System.out.println("Attempting login for: " + request.getEmail());

//         User user = userRepository.findByEmail(request.getEmail())
//                 .orElseThrow(() -> new RuntimeException("User not found"));

//         // ✅ FIX 1: Handle if Password is null in DB
//         String dbPass = user.getPassword();
//         if (dbPass == null || !dbPass.equals(request.getPassword())) {
//             throw new RuntimeException("Invalid credentials");
//         }

//         // ✅ FIX 2: Handle if Role is null in DB (Prevents 500 Error)
//         String dbRole = user.getRole();
//         if (dbRole == null) {
//             // Assign default if missing
//             dbRole = "manager"; 
//         }

//         if (!dbRole.equalsIgnoreCase(request.getRole())) {
//             throw new RuntimeException("Access Denied: You are not authorized as " + request.getRole());
//         }

//         return user;
//     }

//     // 3. FORGOT PASSWORD
//     public String forgotPassword(String email) {
//         User user = userRepository.findByEmail(email)
//                 .orElseThrow(() -> new RuntimeException("User not found with this email"));

//         String otp = String.valueOf(new Random().nextInt(999999 - 100000) + 100000);
        
//         user.setOtp(otp);
//         user.setOtpGeneratedTime(LocalDateTime.now());
//         userRepository.save(user);

//         // NOTE: This might still fail on Office Network, but this is the "Clean" code you asked for.
//         emailUtil.sendOtpEmail(email, otp);

//         return "OTP sent to your email";
//     }

//     // 4. VERIFY OTP
//     public String verifyOtp(String email, String otp, String newPassword) {
//         User user = userRepository.findByEmail(email)
//                 .orElseThrow(() -> new RuntimeException("User not found"));

//         if (user.getOtp() == null || !user.getOtp().equals(otp)) {
//             throw new RuntimeException("Invalid OTP");
//         }

//         if (user.getOtpGeneratedTime() != null && 
//             Duration.between(user.getOtpGeneratedTime(), LocalDateTime.now()).getSeconds() > (5 * 60)) {
//             throw new RuntimeException("OTP has expired. Please regenerate.");
//         }

//         user.setPassword(newPassword); 
//         user.setOtp(null);
//         userRepository.save(user);

//         return "Password reset successfully";
//     }
// }



package com.example.Backend.login.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Backend.login.dto.LoginRequest;
import com.example.Backend.login.dto.RegisterRequest;
import com.example.Backend.login.entity.User;
import com.example.Backend.login.repository.UserRepository;
import com.example.Backend.login.util.EmailUtil;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailUtil emailUtil;

    // 1. REGISTER
    public String register(RegisterRequest request) {
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            throw new RuntimeException("Email already in use");
        }
        
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        userRepository.save(user);
        return "User registered successfully";
    }

    // 2. LOGIN (SAFE VERSION)
    public User login(LoginRequest request) {
        System.out.println("Attempting login for: " + request.getEmail());

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Handle if Password is null in DB
        String dbPass = user.getPassword();
        if (dbPass == null || !dbPass.equals(request.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // Handle if Role is null in DB
        String dbRole = user.getRole();
        if (dbRole == null) {
            dbRole = "manager"; 
        }

        if (!dbRole.equalsIgnoreCase(request.getRole())) {
            throw new RuntimeException("Access Denied: You are not authorized as " + request.getRole());
        }

        return user;
    }

    // 3. FORGOT PASSWORD (UPDATED: CONSOLE ONLY)
    public String forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with this email"));

        // Generate 6-digit OTP
        String otp = String.valueOf(new Random().nextInt(999999 - 100000) + 100000);
        
        user.setOtp(otp);
        user.setOtpGeneratedTime(LocalDateTime.now());
        userRepository.save(user);

        // --- PRINT OTP TO CONSOLE (Workaround for Firewall Block) ---
        System.out.println("\n");
        System.out.println("********************************************");
        System.out.println("* OTP FOR " + email + " : " + otp + "  *");
        System.out.println("********************************************");
        System.out.println("\n");

        // ❌ COMMENTED OUT TO PREVENT HANGING/TIMEOUT
        // emailUtil.sendOtpEmail(email, otp); 

        return "OTP generated (Check Console)";
    }

    // 4. VERIFY OTP
    public String verifyOtp(String email, String otp, String newPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getOtp() == null || !user.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        if (user.getOtpGeneratedTime() != null && 
            Duration.between(user.getOtpGeneratedTime(), LocalDateTime.now()).getSeconds() > (5 * 60)) {
            throw new RuntimeException("OTP has expired. Please regenerate.");
        }

        user.setPassword(newPassword); 
        user.setOtp(null);
        userRepository.save(user);

        return "Password reset successfully";
    }
}