package com.hostel.complaint.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hostel.complaint.dto.WardenRegistrationDto;
import com.hostel.complaint.entity.Warden;
import com.hostel.complaint.repository.WardenRepository;

@Service
public class WardenService {

    private final WardenRepository wardenRepository;
    private final PasswordEncoder passwordEncoder;

    public WardenService(WardenRepository wardenRepository, PasswordEncoder passwordEncoder) {
        this.wardenRepository = wardenRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Warden registers with only Name, Password. The registered name is the
     * login name (stored in the warden_id column, which is unique).
     */
    @Transactional
    public Warden register(WardenRegistrationDto dto) {
        String name = dto.getWardenName().trim();
        if (name.contains("|")) {
            throw new IllegalArgumentException("Name must not contain the '|' character");
        }
        if (wardenRepository.existsByWardenId(name)) {
            throw new IllegalArgumentException("This name is already registered as a warden");
        }
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        Warden warden = Warden.builder()
                .wardenName(name)
                .wardenId(name)                    // login name
                .password(passwordEncoder.encode(dto.getPassword()))
                .role("WARDEN")
                .build();

        return wardenRepository.save(warden);
    }

    /** Lookup by login name (the registered warden name) */
    public Optional<Warden> findByWardenId(String wardenId) {
        return wardenRepository.findByWardenId(wardenId);
    }

    public List<Warden> findAll() {
        return wardenRepository.findAllByOrderByCreatedAtDesc();
    }
}
