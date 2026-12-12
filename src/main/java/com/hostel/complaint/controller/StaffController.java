package com.hostel.complaint.controller;

import com.hostel.complaint.entity.MaintenanceStaff;
import com.hostel.complaint.repository.MaintenanceStaffRepository;
import com.hostel.complaint.service.ComplaintService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/staff")
public class StaffController {

    private final ComplaintService          complaintService;
    private final MaintenanceStaffRepository staffRepository;

    public StaffController(ComplaintService complaintService,
                           MaintenanceStaffRepository staffRepository) {
        this.complaintService = complaintService;
        this.staffRepository  = staffRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        MaintenanceStaff staff = getLoggedInStaff(userDetails);
        model.addAttribute("staff", staff);
        model.addAttribute("complaints", complaintService.getComplaintsForStaff(staff));
        return "staff/dashboard";
    }

    @PostMapping("/complaint/{id}/status")
    public String updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes redirectAttributes) {

        MaintenanceStaff staff = getLoggedInStaff(userDetails);
        try {
            complaintService.updateStatus(id, status, staff);
            redirectAttributes.addFlashAttribute("success", "Status updated to: " + status);
        } catch (SecurityException ex) {
            redirectAttributes.addFlashAttribute("error", "You are not authorised to update this complaint.");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("error", "Failed to update status: " + ex.getMessage());
        }
        return "redirect:/staff/dashboard";
    }

    private MaintenanceStaff getLoggedInStaff(UserDetails userDetails) {
        return staffRepository.findByStaffId(userDetails.getUsername())
                .orElseThrow(() -> new IllegalStateException("Staff member not found"));
    }
}
