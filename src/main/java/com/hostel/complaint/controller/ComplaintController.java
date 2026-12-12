package com.hostel.complaint.controller;

import com.hostel.complaint.dto.ComplaintSubmitDto;
import com.hostel.complaint.entity.Student;
import com.hostel.complaint.service.ComplaintService;
import com.hostel.complaint.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/student/complaint")
public class ComplaintController {

    private final ComplaintService complaintService;
    private final StudentService   studentService;

    public ComplaintController(ComplaintService complaintService, StudentService studentService) {
        this.complaintService = complaintService;
        this.studentService   = studentService;
    }

    private static final List<String> CATEGORIES =
            List.of("Electrical", "Plumbing", "Cleaning", "Wi-Fi", "Furniture", "Other", "Carpenter");
    private static final List<String> PRIORITIES =
            List.of("Low", "Medium", "High");

    @GetMapping("/submit")
    public String submitForm(Model model) {
        model.addAttribute("complaint", new ComplaintSubmitDto());
        model.addAttribute("categories", CATEGORIES);
        model.addAttribute("priorities", PRIORITIES);
        return "student/submit-complaint";
    }

    @PostMapping("/submit")
    public String submitComplaint(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @ModelAttribute("complaint") ComplaintSubmitDto dto,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("categories", CATEGORIES);
            model.addAttribute("priorities", PRIORITIES);
            return "student/submit-complaint";
        }

        Student student = studentService.findByRegisterNumber(userDetails.getUsername())
                .orElseThrow(() -> new IllegalStateException("Student not found"));

        try {
            complaintService.submitComplaint(student, dto);
            redirectAttributes.addFlashAttribute("success",
                    "Complaint submitted and assigned to the appropriate maintenance staff.");
            return "redirect:/student/dashboard";
        } catch (Exception ex) {
            model.addAttribute("error", "Failed to submit complaint: " + ex.getMessage());
            model.addAttribute("categories", CATEGORIES);
            model.addAttribute("priorities", PRIORITIES);
            return "student/submit-complaint";
        }
    }
}
