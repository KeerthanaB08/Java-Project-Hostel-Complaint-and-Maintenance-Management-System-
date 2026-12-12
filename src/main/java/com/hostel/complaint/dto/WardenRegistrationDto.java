package com.hostel.complaint.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Warden registration: Name, Password, Confirm Password only.
 * The warden name doubles as the login name.
 */
public class WardenRegistrationDto {

    @NotBlank(message = "Warden name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    @Pattern(regexp = "^[^|]*$", message = "Name must not contain the '|' character")
    private String wardenName;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @NotBlank(message = "Please confirm your password")
    private String confirmPassword;

    public WardenRegistrationDto() {}

    // Getters
    public String getWardenName()       { return wardenName; }
    public String getPassword()          { return password; }
    public String getConfirmPassword()   { return confirmPassword; }

    // Setters
    public void setWardenName(String wardenName)             { this.wardenName     = wardenName; }
    public void setPassword(String password)                { this.password       = password; }
    public void setConfirmPassword(String confirmPassword)  { this.confirmPassword = confirmPassword; }
}
