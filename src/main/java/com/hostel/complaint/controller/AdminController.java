package com.hostel.complaint.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hostel.complaint.entity.AdminUser;
import com.hostel.complaint.service.AdminService;
import com.hostel.complaint.service.ComplaintService;
import com.hostel.complaint.service.StaffService;
import com.hostel.complaint.service.StudentService;
import com.hostel.complaint.service.WardenService;

/**
 * Admin dashboard: full visibility and user management across
 * students, staff, wardens and complaints.
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ComplaintService complaintService;
    private final StudentService   studentService;
    private final StaffService     staffService;
    private final WardenService    wardenService;
    private final AdminService     adminService;

    public AdminController(ComplaintService complaintService,
                           StudentService studentService,
                           StaffService staffService,
                           WardenService wardenService,
                           AdminService adminService) {
        this.complaintService = complaintService;
        this.studentService   = studentService;
        this.staffService     = staffService;
        this.wardenService    = wardenService;
        this.adminService     = adminService;
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        AdminUser admin = adminService.findByUsername(userDetails.getUsername()).orElse(null);
        model.addAttribute("admin", admin);

        // Stats
        model.addAttribute("totalComplaints",  complaintService.countAll());
        model.addAttribute("assignedCount",   complaintService.countByStatus("Assigned"));
        model.addAttribute("inProgressCount", complaintService.countByStatus("In Progress"));
        model.addAttribute("resolvedCount",   complaintService.countByStatus("Resolved"));
        model.addAttribute("totalStudents",   studentService.findAll().size());
        model.addAttribute("totalStaff",      staffService.findAll().size());
        model.addAttribute("totalWardens",    wardenService.findAll().size());

        // Management lists
        model.addAttribute("complaints", complaintService.getAllComplaints());
        model.addAttribute("students",  studentService.findAll());
        model.addAttribute("staff",      staffService.findAll());
        model.addAttribute("wardens",    wardenService.findAll());

        return "admin/dashboard";
    }
}
