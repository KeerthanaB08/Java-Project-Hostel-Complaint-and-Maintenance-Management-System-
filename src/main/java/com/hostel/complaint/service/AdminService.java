package com.hostel.complaint.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hostel.complaint.dto.AdminRegistrationDto;
import com.hostel.complaint.entity.AdminUser;
import com.hostel.complaint.repository.AdminUserRepository;

@Service
public class AdminService {

    private final AdminUserRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(AdminUserRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Admin registers with only Name, Password. The registered name is the
     * login name (stored in the username column, which is unique).
     */
    @Transactional
    public AdminUser register(AdminRegistrationDto dto) {
        String name = dto.getAdminName().trim();
        if (name.contains("|")) {
            throw new IllegalArgumentException("Name must not contain the '|' character");
        }
        if (adminRepository.existsByUsername(name)) {
            throw new IllegalArgumentException("This name is already registered as an admin");
        }
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        AdminUser admin = AdminUser.builder()
                .adminName(name)
                .username(name)                    // login name
                .password(passwordEncoder.encode(dto.getPassword()))
                .role("ADMIN")
                .build();

        return adminRepository.save(admin);
    }

    /** Lookup by login name (the registered admin name) */
    public Optional<AdminUser> findByUsername(String username) {
        return adminRepository.findByUsername(username);
    }

    public List<AdminUser> findAll() {
        return adminRepository.findAllByOrderByIdAsc();
    }
}
