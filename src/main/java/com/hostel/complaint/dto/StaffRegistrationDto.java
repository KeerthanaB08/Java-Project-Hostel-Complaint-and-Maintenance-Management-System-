package com.hostel.complaint.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Staff registration: Name, Department, Password, Confirm Password only.
 * The staff name doubles as the login name.
 */
public class StaffRegistrationDto {

    @NotBlank(message = "Staff name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    @Pattern(regexp = "^[^|]*$", message = "Name must not contain the '|' character")
    private String staffName;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @NotBlank(message = "Please confirm your password")
    private String confirmPassword;

    @NotBlank(message = "Department is required")
    private String category;

    public StaffRegistrationDto() {}

    // Getters
    public String getStaffName()      { return staffName; }
    public String getPassword()       { return password; }
    public String getConfirmPassword() { return confirmPassword; }
    public String getCategory()       { return category; }

    // Setters
    public void setStaffName(String staffName)              { this.staffName    = staffName; }
    public void setPassword(String password)               { this.password     = password; }
    public void setConfirmPassword(String confirmPassword)  { this.confirmPassword = confirmPassword; }
    public void setCategory(String category)               { this.category     = category; }
}
