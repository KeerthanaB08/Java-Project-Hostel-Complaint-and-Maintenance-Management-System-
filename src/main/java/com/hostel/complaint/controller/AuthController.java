
package com.hostel.complaint.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.hostel.complaint.dto.StudentRegistrationDto;
import com.hostel.complaint.service.StudentService;

import jakarta.validation.Valid;

@Controller
public class AuthController {

    private final StudentService studentService;

    public AuthController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Student registration page
    @GetMapping("/register")
    public String registerPage(Model model) {
        if (model.getAttribute("student") == null) {
            model.addAttribute("student", new StudentRegistrationDto());
        }
        return "register";
    }

    // Student registration only
    @PostMapping("/register/student")
    public String registerStudent(
            @Valid @ModelAttribute("student") StudentRegistrationDto dto,
            BindingResult result,
            Model model,
            RedirectAttributes ra) {

        if (result.hasErrors()) {
            return "register";
        }

        try {
            studentService.register(dto);

            ra.addFlashAttribute(
                    "success",
                    "Student registration successful! Please log in."
            );

            return "redirect:/login";

        } catch (IllegalArgumentException ex) {

            model.addAttribute("error", ex.getMessage());
            return "register";
        }
    }
}
