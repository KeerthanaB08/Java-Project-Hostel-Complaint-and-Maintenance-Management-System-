package com.hostel.complaint.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hostel.complaint.dto.StaffRegistrationDto;
import com.hostel.complaint.entity.MaintenanceStaff;
import com.hostel.complaint.repository.MaintenanceStaffRepository;

@Service
public class StaffService {

    /** The seven valid staff departments (maps 1:1 with complaint categories) */
    public static final Set<String> VALID_CATEGORIES = Set.of(
            "Electrical", "Plumbing", "Cleaning", "Wi-Fi", "Furniture", "Carpenter", "Other");

    private final MaintenanceStaffRepository staffRepository;
    private final PasswordEncoder passwordEncoder;

    public StaffService(MaintenanceStaffRepository staffRepository, PasswordEncoder passwordEncoder) {
        this.staffRepository = staffRepository;
        this.passwordEncoder  = passwordEncoder;
    }

    /**
     * Staff register with only Name, Department, Password.
     * The registered name is the login name (stored in the staff_id column,
     * which is unique) — duplicate staff names are blocked, while the same
     * name in another role table remains allowed.
     */
    @Transactional
    public MaintenanceStaff register(StaffRegistrationDto dto) {
        if (!VALID_CATEGORIES.contains(dto.getCategory())) {
            throw new IllegalArgumentException("Invalid department selected");
        }
        String name = dto.getStaffName().trim();
        if (name.contains("|")) {
            throw new IllegalArgumentException("Name must not contain the '|' character");
        }
        if (staffRepository.existsByStaffId(name)) {
            throw new IllegalArgumentException("This name is already registered as a staff member");
        }
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        MaintenanceStaff staff = MaintenanceStaff.builder()
                .staffName(name)
                .staffId(name)                    // login name
                .category(dto.getCategory())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role("STAFF")
                .build();

        return staffRepository.save(staff);
    }

    /** Lookup by login name (the registered staff name) */
    public Optional<MaintenanceStaff> findByStaffId(String staffId) {
        return staffRepository.findByStaffId(staffId);
    }

    public List<MaintenanceStaff> findAll() {
        return staffRepository.findAllByOrderByCategoryAscStaffIdAsc();
    }

    public List<MaintenanceStaff> findByCategory(String category) {
        return staffRepository.findAllByCategory(category);
    }
}
