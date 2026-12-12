package com.hostel.complaint.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.hostel.complaint.entity.Student;
import com.hostel.complaint.service.ComplaintService;
import com.hostel.complaint.service.StudentService;

/**
 * Student registration now lives in AuthController (/register).
 * This controller handles the student dashboard only.
 */
@Controller
public class StudentController {

    private final StudentService   studentService;
    private final ComplaintService complaintService;

    public StudentController(StudentService studentService, ComplaintService complaintService) {
        this.studentService   = studentService;
        this.complaintService = complaintService;
    }

    @GetMapping("/student/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        Student student = getLoggedInStudent(userDetails);
        model.addAttribute("student", student);
        model.addAttribute("complaints", complaintService.getComplaintsForStudent(student));
        return "student/dashboard";
    }

    private Student getLoggedInStudent(UserDetails userDetails) {
        return studentService.findByRegisterNumber(userDetails.getUsername())
                .orElseThrow(() -> new IllegalStateException("Logged-in student not found"));
    }
}
