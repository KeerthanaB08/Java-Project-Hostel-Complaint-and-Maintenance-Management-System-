
package com.hostel.complaint.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hostel.complaint.entity.Complaint;
import com.hostel.complaint.entity.MaintenanceStaff;
import com.hostel.complaint.entity.Student;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    // Student: Only their own complaints
    List<Complaint> findByStudentOrderBySubmittedAtDesc(Student student);

    // Staff: Only complaints assigned to them
    List<Complaint> findByAssignedStaffOrderBySubmittedAtDesc(
            MaintenanceStaff staff);

    // Admin: All complaints
    List<Complaint> findAllByOrderBySubmittedAtDesc();

    // Warden: Complaints belonging to their floor
    List<Complaint> findByStudent_FloorOrderBySubmittedAtDesc(String floor);

    // Warden: Complaints belonging to selected hostel and floor
    List<Complaint> findByStudent_HostelAndStudent_FloorOrderBySubmittedAtDesc(
            String hostel, String floor);

    // Count by status
    long countByStatus(String status);

    // Count complaints for a student
    long countByStudent(Student student);

    // Complaints by category
    @Query("SELECT c FROM Complaint c WHERE c.category = :category ORDER BY c.submittedAt DESC")
    List<Complaint> findByCategory(@Param("category") String category);

    // Open complaints assigned to a staff member
    long countByAssignedStaffAndStatusNot(
            MaintenanceStaff staff, String status);

    // Count complaints belonging to a particular floor
    long countByStudent_Floor(String floor);

    // Count complaints by floor and status
    long countByStudent_FloorAndStatus(String floor, String status);

    // Count complaints belonging to selected hostel and floor
    long countByStudent_HostelAndStudent_Floor(
            String hostel, String floor);

    // Count complaints by hostel, floor and status
    long countByStudent_HostelAndStudent_FloorAndStatus(
            String hostel, String floor, String status);
}
