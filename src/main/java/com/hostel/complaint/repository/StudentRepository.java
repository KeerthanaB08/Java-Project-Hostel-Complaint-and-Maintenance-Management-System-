
package com.hostel.complaint.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hostel.complaint.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByRegisterNumber(String registerNumber);

    boolean existsByRegisterNumber(String registerNumber);

    boolean existsByEmail(String email);

    List<Student> findAllByOrderByCreatedAtDesc();

    // Get students belonging to a particular floor
    List<Student> findByFloorOrderByCreatedAtDesc(String floor);

    // Get students belonging to selected hostel and floor
    List<Student> findByHostelAndFloorOrderByCreatedAtDesc(
            String hostel, String floor);
}
