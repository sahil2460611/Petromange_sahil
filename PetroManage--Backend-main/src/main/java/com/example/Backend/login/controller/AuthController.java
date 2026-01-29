// package com.example.Backend.login.controller;

// import java.util.HashMap;
// import java.util.Map;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.CrossOrigin;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.Backend.login.dto.LoginRequest;
// import com.example.Backend.login.dto.OtpVerificationRequest;
// import com.example.Backend.login.dto.RegisterRequest;
// import com.example.Backend.login.entity.User;
// import com.example.Backend.login.service.UserService;

// @RestController
// @RequestMapping("/auth")
// // ✅ THE FIX: Use 'originPatterns' instead of 'origins'
// @CrossOrigin(originPatterns = "http://localhost:5173", allowCredentials = "true") 
// public class AuthController {

//     @Autowired
//     private UserService userService;

//     @PostMapping("/register")
//     public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
//         try {
//             return ResponseEntity.ok(userService.register(request));
//         } catch (RuntimeException e) {
//             return ResponseEntity.badRequest().body(e.getMessage());
//         }
//     }

//     @PostMapping("/login")
//     public ResponseEntity<?> login(@RequestBody LoginRequest request) {
//         try {
//             User user = userService.login(request);
            
//             // Return specific fields to avoid Date/JSON crashes
//             Map<String, String> response = new HashMap<>();
//             response.put("message", "Login Successful");
//             response.put("name", user.getName());
//             response.put("role", user.getRole());
//             response.put("email", user.getEmail());
            
//             return ResponseEntity.ok(response);
//         } catch (RuntimeException e) {
//             e.printStackTrace(); 
//             return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
//         }
//     }

//     @PostMapping("/forgot-password")
//     public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> payload) {
//         try {
//             return ResponseEntity.ok(userService.forgotPassword(payload.get("email")));
//         } catch (RuntimeException e) {
//             return ResponseEntity.badRequest().body(e.getMessage());
//         }
//     }

//     @PutMapping("/reset-password")
//     public ResponseEntity<?> resetPassword(@RequestBody OtpVerificationRequest request) {
//         try {
//             return ResponseEntity.ok(userService.verifyOtp(request.getEmail(), request.getOtp(), request.getNewPassword()));
//         } catch (RuntimeException e) {
//             return ResponseEntity.badRequest().body(e.getMessage());
//         }
//     }
// }



package com.example.Backend.login.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping; // Imports POST, PUT, etc.
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Backend.login.dto.LoginRequest;
import com.example.Backend.login.dto.OtpVerificationRequest;
import com.example.Backend.login.dto.RegisterRequest;
import com.example.Backend.login.entity.User;
import com.example.Backend.login.service.UserService;

@RestController
@RequestMapping("/auth")

public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            return ResponseEntity.ok(userService.register(request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            User user = userService.login(request);
            
            // Return simple data (No full User object to avoid crashes)
            Map<String, String> response = new HashMap<>();
            response.put("message", "Login Successful");
            response.put("name", user.getName());
            response.put("role", user.getRole());
            response.put("email", user.getEmail());
            
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> payload) {
        try {
            return ResponseEntity.ok(userService.forgotPassword(payload.get("email")));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody OtpVerificationRequest request) {
        try {
            return ResponseEntity.ok(userService.verifyOtp(request.getEmail(), request.getOtp(), request.getNewPassword()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}