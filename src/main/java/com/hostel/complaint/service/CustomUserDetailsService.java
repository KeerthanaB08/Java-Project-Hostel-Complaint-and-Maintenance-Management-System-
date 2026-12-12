
package com.hostel.complaint.service;

import java.util.Collections;
import java.util.Optional;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.hostel.complaint.entity.AdminUser;
import com.hostel.complaint.entity.MaintenanceStaff;
import com.hostel.complaint.entity.Student;
import com.hostel.complaint.entity.Warden;

import com.hostel.complaint.repository.AdminUserRepository;
import com.hostel.complaint.repository.MaintenanceStaffRepository;
import com.hostel.complaint.repository.StudentRepository;
import com.hostel.complaint.repository.WardenRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final StudentRepository studentRepository;
    private final MaintenanceStaffRepository staffRepository;
    private final WardenRepository wardenRepository;
    private final AdminUserRepository adminRepository;

    public CustomUserDetailsService(
            StudentRepository studentRepository,
            MaintenanceStaffRepository staffRepository,
            WardenRepository wardenRepository,
            AdminUserRepository adminRepository) {

        this.studentRepository = studentRepository;
        this.staffRepository = staffRepository;
        this.wardenRepository = wardenRepository;
        this.adminRepository = adminRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String combined)
            throws UsernameNotFoundException {

        if (combined == null || !combined.contains("|")) {
            throw new UsernameNotFoundException("Invalid login request");
        }

        int separator = combined.indexOf('|');

        String role = combined.substring(0, separator).trim();
        String loginId = combined.substring(separator + 1).trim();

        if (loginId.isBlank()) {
            throw new UsernameNotFoundException("Login ID is required");
        }

        switch (role) {

            // STUDENT LOGIN
            case "STUDENT" -> {

                Optional<Student> student =
                        studentRepository.findByRegisterNumber(loginId);

                if (student.isPresent()) {

                    Student st = student.get();

                    return new User(
                            st.getRegisterNumber(),
                            st.getPassword(),
                            Collections.singletonList(
                                    new SimpleGrantedAuthority("ROLE_STUDENT")
                            )
                    );
                }
            }

            // STAFF LOGIN
            case "STAFF" -> {

                Optional<MaintenanceStaff> staff =
                        staffRepository.findByStaffId(loginId);

                if (staff.isPresent()) {

                    MaintenanceStaff st = staff.get();

                    return new User(
                            st.getStaffId(),
                            st.getPassword(),
                            Collections.singletonList(
                                    new SimpleGrantedAuthority("ROLE_STAFF")
                            )
                    );
                }
            }

            // WARDEN LOGIN
            case "WARDEN" -> {

                Optional<Warden> warden =
                        wardenRepository.findByWardenId(loginId);

                if (warden.isPresent()) {

                    Warden wd = warden.get();

                    return new User(
                            wd.getWardenId(),
                            wd.getPassword(),
                            Collections.singletonList(
                                    new SimpleGrantedAuthority("ROLE_WARDEN")
                            )
                    );
                }
            }

            // ADMIN LOGIN
            case "ADMIN" -> {

                Optional<AdminUser> admin =
                        adminRepository.findByUsername(loginId);

                if (admin.isPresent()) {

                    AdminUser ad = admin.get();

                    return new User(
                            ad.getUsername(),
                            ad.getPassword(),
                            Collections.singletonList(
                                    new SimpleGrantedAuthority("ROLE_ADMIN")
                            )
                    );
                }
            }

            default -> throw new UsernameNotFoundException(
                    "Invalid user role"
            );
        }

        throw new UsernameNotFoundException(
                "User not found for selected role"
        );
    }
}
