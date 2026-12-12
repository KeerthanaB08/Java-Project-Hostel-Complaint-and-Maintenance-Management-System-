
package com.hostel.complaint.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hostel.complaint.entity.Warden;
import com.hostel.complaint.repository.WardenRepository;
import com.hostel.complaint.service.ComplaintService;
import com.hostel.complaint.service.StaffService;
import com.hostel.complaint.service.StudentService;

@Controller
@RequestMapping("/warden")
public class WardenController {

    private final ComplaintService complaintService;
    private final StudentService studentService;
    private final StaffService staffService;
    private final WardenRepository wardenRepository;

    public WardenController(
            ComplaintService complaintService,
            StudentService studentService,
            StaffService staffService,
            WardenRepository wardenRepository) {

        this.complaintService = complaintService;
        this.studentService = studentService;
        this.staffService = staffService;
        this.wardenRepository = wardenRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(
            @AuthenticationPrincipal UserDetails userDetails,
            HttpSession session,
            Model model) {

        // Check logged-in user
        if (userDetails == null) {
            return "redirect:/login";
        }

        // Find logged-in Warden using Warden ID
        Warden warden = wardenRepository
                .findByWardenId(userDetails.getUsername())
                .orElse(null);

        if (warden == null ||
                warden.getFloor() == null ||
                warden.getFloor().isBlank()) {

            session.invalidate();
            return "redirect:/login?error=true";
        }

        // Get selected hostel from login session
        String hostel = (String) session.getAttribute("wardenHostel");

        if (hostel == null || hostel.isBlank()) {
            session.invalidate();
            return "redirect:/login?error=true";
        }

        String floor = warden.getFloor().trim();
        hostel = hostel.trim();

        // Dashboard details
        model.addAttribute("warden", warden);
        model.addAttribute("hostel", hostel);
        model.addAttribute("floor", floor);

        // Complaints matching selected hostel and floor
        model.addAttribute(
                "complaints",
                complaintService.getComplaintsForHostelAndFloor(
                        hostel, floor));

        // Total complaints
        model.addAttribute(
                "totalComplaints",
                complaintService.countComplaintsForHostelAndFloor(
                        hostel, floor));

        // Assigned complaints
        model.addAttribute(
                "assignedCount",
                complaintService.countComplaintsForHostelAndFloorByStatus(
                        hostel, floor, "Assigned"));

        // In Progress complaints
        model.addAttribute(
                "inProgressCount",
                complaintService.countComplaintsForHostelAndFloorByStatus(
                        hostel, floor, "In Progress"));

        // Resolved complaints
        model.addAttribute(
                "resolvedCount",
                complaintService.countComplaintsForHostelAndFloorByStatus(
                        hostel, floor, "Resolved"));

        // Students matching selected hostel and floor
        model.addAttribute(
                "students",
                studentService.findStudentsByHostelAndFloor(
                        hostel, floor));

        // Maintenance staff list
        model.addAttribute("staff", staffService.findAll());

        return "warden/dashboard";
    }
}
