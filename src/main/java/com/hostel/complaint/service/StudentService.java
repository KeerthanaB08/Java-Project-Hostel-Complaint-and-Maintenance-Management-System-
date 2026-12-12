
package com.hostel.complaint.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hostel.complaint.dto.StudentRegistrationDto;
import com.hostel.complaint.entity.Student;
import com.hostel.complaint.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    private static final Set<String> VALID_FLOORS = Set.of(
            "Ground Floor",
            "First Floor",
            "Second Floor"
    );

    private static final Set<String> VALID_HOSTELS = Set.of(
            "Janakiammal",
            "Immaculate Mary",
            "Rosary",
            "Mother Teresa"
    );

    public StudentService(StudentRepository studentRepository,
                          PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean isValidRoomNumber(String roomNumber) {
        return roomNumber != null &&
               roomNumber.matches("^[1-9][0-9]*$");
    }

    @Transactional
    public Student register(StudentRegistrationDto dto) {

        if (studentRepository.existsByRegisterNumber(dto.getRegisterNumber())) {
            throw new IllegalArgumentException(
                    "This Register Number is already in use");
        }

        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException(
                    "This email is already registered");
        }

        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        if (dto.getFloor() == null ||
                !VALID_FLOORS.contains(dto.getFloor().trim())) {
            throw new IllegalArgumentException("Please select a valid floor");
        }

        if (dto.getHostel() == null ||
                !VALID_HOSTELS.contains(dto.getHostel().trim())) {
            throw new IllegalArgumentException("Please select a valid hostel");
        }

        if (!isValidRoomNumber(dto.getRoomNumber())) {
            throw new IllegalArgumentException("Invalid room number");
        }

        Student student = Student.builder()
                .studentName(dto.getStudentName().trim())
                .registerNumber(dto.getRegisterNumber().trim())
                .email(dto.getEmail().trim().toLowerCase())
                .roomNumber(dto.getRoomNumber().trim())
                .floor(dto.getFloor().trim())
                .hostel(dto.getHostel().trim())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role("STUDENT")
                .build();

        return studentRepository.save(student);
    }

    public Optional<Student> findByRegisterNumber(String registerNumber) {
        return studentRepository.findByRegisterNumber(registerNumber);
    }

    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    public List<Student> findAll() {
        return studentRepository.findAllByOrderByCreatedAtDesc();
    }

    // Get students belonging to a particular floor
    public List<Student> findStudentsByFloor(String floor) {
        return studentRepository.findByFloorOrderByCreatedAtDesc(floor);
    }

    // Get students belonging to the selected hostel and floor
    public List<Student> findStudentsByHostelAndFloor(
            String hostel, String floor) {

        return studentRepository
                .findByHostelAndFloorOrderByCreatedAtDesc(hostel, floor);
    }
}
