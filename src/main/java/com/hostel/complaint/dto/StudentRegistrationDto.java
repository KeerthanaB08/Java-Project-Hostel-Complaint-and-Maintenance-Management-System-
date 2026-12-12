
package com.hostel.complaint.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class StudentRegistrationDto {

    @NotBlank(message = "Student name is required")
    @Size(min = 2, max = 100,
          message = "Name must be between 2 and 100 characters")
    private String studentName;

    @NotBlank(message = "Register number is required")
    @Size(min = 3, max = 50,
          message = "Register number must be between 3 and 50 characters")
    private String registerNumber;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Room number is required")
    @Pattern(regexp = "^[1-9][0-9]*$",
             message = "Room number must be a positive number")
    private String roomNumber;

    @NotBlank(message = "Please select your floor")
    private String floor;

    @NotBlank(message = "Please select your hostel")
    @Pattern(
        regexp = "^(Janakiammal|Immaculate Mary|Rosary|Mother Teresa)$",
        message = "Please select a valid hostel"
    )
    private String hostel;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @NotBlank(message = "Please confirm your password")
    private String confirmPassword;

    public StudentRegistrationDto() {}

    // Getters
    public String getStudentName() {
        return studentName;
    }

    public String getRegisterNumber() {
        return registerNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getFloor() {
        return floor;
    }

    public String getHostel() {
        return hostel;
    }

    public String getPassword() {
        return password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    // Setters
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setRegisterNumber(String registerNumber) {
        this.registerNumber = registerNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public void setHostel(String hostel) {
        this.hostel = hostel;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}
