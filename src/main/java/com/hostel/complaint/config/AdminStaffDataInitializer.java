
package com.hostel.complaint.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.hostel.complaint.entity.AdminUser;
import com.hostel.complaint.entity.MaintenanceStaff;
import com.hostel.complaint.repository.AdminUserRepository;
import com.hostel.complaint.repository.MaintenanceStaffRepository;

@Component
public class AdminStaffDataInitializer implements CommandLineRunner {

    private final AdminUserRepository adminRepository;
    private final MaintenanceStaffRepository staffRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminStaffDataInitializer(
            AdminUserRepository adminRepository,
            MaintenanceStaffRepository staffRepository,
            PasswordEncoder passwordEncoder) {

        this.adminRepository = adminRepository;
        this.staffRepository = staffRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        createAdmin();

        createStaff("ELEC01", "Electrical Staff", "Electrical");
        createStaff("PLUM01", "Plumbing Staff", "Plumbing");
        createStaff("CLEA01", "Cleaning Staff", "Cleaning");
        createStaff("WIFI01", "WiFi Staff", "WiFi");
        createStaff("FURN01", "Furniture Staff", "Furniture");
        createStaff("CARP01", "Carpenter Staff", "Carpenter");
        createStaff("OTHE01", "Other Staff", "Other");

        System.out.println("Admin and Staff accounts initialized!");
    }

    private void createAdmin() {

        AdminUser admin = adminRepository
                .findByUsername("ADMIN01")
                .orElseGet(AdminUser::new);

        admin.setUsername("ADMIN01");
        admin.setAdminName("Shakila");
        admin.setRole("ADMIN");

        if (admin.getId() == null) {
            admin.setPassword(passwordEncoder.encode("admin01"));
        }

        adminRepository.save(admin);

        System.out.println("Admin account initialized: ADMIN01 - Shakila");
    }

    private void createStaff(
            String staffId,
            String staffName,
            String category) {

        if (!staffRepository.existsByStaffId(staffId)) {

            MaintenanceStaff staff = new MaintenanceStaff();

            staff.setStaffId(staffId);
            staff.setStaffName(staffName);
            staff.setCategory(category);
            staff.setPassword(passwordEncoder.encode("staff01"));
            staff.setRole("STAFF");

            staffRepository.save(staff);

            System.out.println("Staff account created: " + staffId);
        }
    }
}
