package com.hostel.complaint.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hostel.complaint.entity.MaintenanceStaff;

@Repository
public interface MaintenanceStaffRepository extends JpaRepository<MaintenanceStaff, Long> {

    Optional<MaintenanceStaff> findByStaffId(String staffId);

    /** All staff members in a department (supports multiple staff per category) */
    List<MaintenanceStaff> findAllByCategory(String category);

    List<MaintenanceStaff> findAllByOrderByCategoryAscStaffIdAsc();

    boolean existsByStaffId(String staffId);
}
