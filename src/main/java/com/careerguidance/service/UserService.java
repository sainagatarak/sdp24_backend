package com.careerguidance.service;

import com.careerguidance.dto.LoginRequest;
import com.careerguidance.dto.LoginResponse;
import com.careerguidance.dto.RegisterRequest;
import com.careerguidance.entity.User;
import com.careerguidance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // ── Register ──────────────────────────────────────────────────────────────
    public LoginResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already registered. Please login.");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Map role (block ADMIN registration from public API)
        User.Role role = User.Role.USER;
        if (request.getRole() != null) {
            try {
                User.Role requested = User.Role.valueOf(request.getRole().toUpperCase());
                if (requested == User.Role.COUNSELOR) {
                    role = User.Role.COUNSELOR;
                }
                // ADMIN role silently falls back to USER for security
            } catch (IllegalArgumentException ignored) {
                // Unknown role → default to USER
            }
        }
        user.setRole(role);
        
        // Save the document path if provided
        if (request.getDocumentPath() != null && !request.getDocumentPath().isEmpty()) {
            user.setDocumentPath(request.getDocumentPath());
        }

        // New accounts (except ADMIN) are PENDING by default
        if (role == User.Role.ADMIN) {
            user.setStatus(User.ApprovalStatus.APPROVED);
        } else {
            user.setStatus(User.ApprovalStatus.PENDING);
        }

        User saved = userRepository.save(user);
        return buildResponse(saved, "Registration successful! " + 
            (role == User.Role.ADMIN ? "Welcome aboard." : "Your account is pending admin approval."));
    }

    // ── Login ─────────────────────────────────────────────────────────────────
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password."));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password.");
        }

        if (user.getStatus() == User.ApprovalStatus.PENDING) {
            throw new RuntimeException("Your account is pending admin approval. Please wait.");
        }
        
        if (user.getStatus() == User.ApprovalStatus.REJECTED) {
            throw new RuntimeException("Your account has been rejected by the admin.");
        }

        return buildResponse(user, "Login successful!");
    }

    // ── Get All Users (Admin) ─────────────────────────────────────────────────
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getPendingUsers() {
        return userRepository.findByStatus(User.ApprovalStatus.PENDING);
    }

    public User updateUserStatus(Long id, User.ApprovalStatus status) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setStatus(status);
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // ── Helper ────────────────────────────────────────────────────────────────
    private LoginResponse buildResponse(User user, String message) {
        LoginResponse response = new LoginResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());
        response.setMessage(message);
        return response;
    }
}
