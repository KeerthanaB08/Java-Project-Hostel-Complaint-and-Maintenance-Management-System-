
package com.hostel.complaint.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hostel.complaint.dto.ComplaintSubmitDto;
import com.hostel.complaint.entity.Complaint;
import com.hostel.complaint.entity.MaintenanceStaff;
import com.hostel.complaint.entity.Student;
import com.hostel.complaint.repository.ComplaintRepository;
import com.hostel.complaint.repository.MaintenanceStaffRepository;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final MaintenanceStaffRepository staffRepository;

    public ComplaintService(
            ComplaintRepository complaintRepository,
            MaintenanceStaffRepository staffRepository) {

        this.complaintRepository = complaintRepository;
        this.staffRepository = staffRepository;
    }

    @Transactional
    public Complaint submitComplaint(Student student, ComplaintSubmitDto dto) {

        String staffCategory = resolveStaffCategory(dto.getCategory());
        MaintenanceStaff chosen = pickStaffForCategory(staffCategory);

        Complaint complaint = Complaint.builder()
                .student(student)
                .assignedStaff(chosen)
                .category(dto.getCategory())
                .description(dto.getDescription().trim())
                .priority(dto.getPriority())
                .status("Assigned")
                .build();

        return complaintRepository.save(complaint);
    }

    private String resolveStaffCategory(String complaintCategory) {

        if (complaintCategory == null) {
            return "Other";
        }

        String category = complaintCategory.trim()
                .replace("-", "")
                .replace(" ", "")
                .toLowerCase();

        return switch (category) {
            case "electrical" -> "Electrical";
            case "plumbing" -> "Plumbing";
            case "cleaning" -> "Cleaning";
            case "wifi" -> "WiFi";
            case "furniture" -> "Furniture";
            case "carpenter" -> "Carpenter";
            default -> "Other";
        };
    }

    private MaintenanceStaff pickStaffForCategory(String category) {

        List<MaintenanceStaff> candidates =
                staffRepository.findAllByCategory(category);

        if (candidates.isEmpty()) {
            throw new IllegalStateException(
                    "No maintenance staff is currently registered for the "
                    + category + " department. Your complaint could not be assigned. "
                    + "Please try again later or contact the admin.");
        }

        MaintenanceStaff chosen = candidates.get(0);
        long minOpen = Long.MAX_VALUE;

        for (MaintenanceStaff staff : candidates) {

            long open = complaintRepository
                    .countByAssignedStaffAndStatusNot(staff, "Resolved");

            if (open < minOpen) {
                minOpen = open;
                chosen = staff;

                if (open == 0) {
                    break;
                }
            }
        }

        return chosen;
    }

    // Student: Only their own complaints
    public List<Complaint> getComplaintsForStudent(Student student) {
        return complaintRepository
                .findByStudentOrderBySubmittedAtDesc(student);
    }

    // Staff: Only complaints assigned to them
    public List<Complaint> getComplaintsForStaff(MaintenanceStaff staff) {
        return complaintRepository
                .findByAssignedStaffOrderBySubmittedAtDesc(staff);
    }

    // Admin: All complaints
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAllByOrderBySubmittedAtDesc();
    }

    // Warden: Only complaints from their selected floor
    public List<Complaint> getComplaintsForFloor(String floor) {
        return complaintRepository
                .findByStudent_FloorOrderBySubmittedAtDesc(floor);
    }

    // Warden: Complaints from selected hostel and floor
    public List<Complaint> getComplaintsForHostelAndFloor(
            String hostel, String floor) {

        return complaintRepository
                .findByStudent_HostelAndStudent_FloorOrderBySubmittedAtDesc(
                        hostel, floor);
    }

    // Warden: Total complaints on their floor
    public long countComplaintsForFloor(String floor) {
        return complaintRepository.countByStudent_Floor(floor);
    }

    // Warden: Total complaints for selected hostel and floor
    public long countComplaintsForHostelAndFloor(
            String hostel, String floor) {

        return complaintRepository
                .countByStudent_HostelAndStudent_Floor(hostel, floor);
    }

    // Warden: Status counts for their floor
    public long countComplaintsForFloorByStatus(String floor, String status) {
        return complaintRepository
                .countByStudent_FloorAndStatus(floor, status);
    }

    // Warden: Status counts for selected hostel and floor
    public long countComplaintsForHostelAndFloorByStatus(
            String hostel, String floor, String status) {

        return complaintRepository
                .countByStudent_HostelAndStudent_FloorAndStatus(
                        hostel, floor, status);
    }

    public Optional<Complaint> findById(Long id) {
        return complaintRepository.findById(id);
    }

    @Transactional
    public void updateStatus(
            Long complaintId,
            String newStatus,
            MaintenanceStaff requestingStaff) {

        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Complaint not found"));

        if (complaint.getAssignedStaff() == null
                || !complaint.getAssignedStaff().getId()
                        .equals(requestingStaff.getId())) {

            throw new SecurityException(
                    "You are not authorised to update this complaint");
        }

        List<String> validStatuses =
                List.of("Assigned", "In Progress", "Resolved");

        if (!validStatuses.contains(newStatus)) {
            throw new IllegalArgumentException(
                    "Invalid status: " + newStatus);
        }

        complaint.setStatus(newStatus);
        complaintRepository.save(complaint);
    }

    public long countByStatus(String status) {
        return complaintRepository.countByStatus(status);
    }

    public long countAll() {
        return complaintRepository.count();
    }
}
