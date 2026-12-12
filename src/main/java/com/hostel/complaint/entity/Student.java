
package com.hostel.complaint.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "register_number", nullable = false, unique = true, length = 50)
    @NotBlank(message = "Register number is required")
    private String registerNumber;

    @Column(name = "student_name", nullable = false, length = 100)
    @NotBlank(message = "Student name is required")
    private String studentName;

    @Column(name = "email", length = 150)
    @Email(message = "Invalid email format")
    private String email;

    @Column(name = "room_number", nullable = false, length = 20)
    @NotBlank(message = "Room number is required")
    @Pattern(regexp = "^[1-9][0-9]*$", message = "Room number must be a positive number")
    private String roomNumber;

    @Column(name = "floor", nullable = false, length = 30)
    @NotBlank(message = "Floor is required")
    private String floor;

    @Column(name = "hostel", nullable = false, length = 100)
    @NotBlank(message = "Hostel selection is required")
    private String hostel;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false, length = 20)
    private String role = "STUDENT";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Complaint> complaints;

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (role == null) {
            role = "STUDENT";
        }
    }

    // Getters
    public Long getId() { return id; }
    public String getRegisterNumber() { return registerNumber; }
    public String getStudentName() { return studentName; }
    public String getEmail() { return email; }
    public String getRoomNumber() { return roomNumber; }
    public String getFloor() { return floor; }
    public String getHostel() { return hostel; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<Complaint> getComplaints() { return complaints; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setRegisterNumber(String registerNumber) { this.registerNumber = registerNumber; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public void setEmail(String email) { this.email = email; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public void setFloor(String floor) { this.floor = floor; }
    public void setHostel(String hostel) { this.hostel = hostel; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setComplaints(List<Complaint> complaints) { this.complaints = complaints; }

    // Builder
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final Student s = new Student();

        public Builder studentName(String v) {
            s.studentName = v;
            return this;
        }

        public Builder registerNumber(String v) {
            s.registerNumber = v;
            return this;
        }

        public Builder email(String v) {
            s.email = v;
            return this;
        }

        public Builder roomNumber(String v) {
            s.roomNumber = v;
            return this;
        }

        public Builder floor(String v) {
            s.floor = v;
            return this;
        }

        public Builder hostel(String v) {
            s.hostel = v;
            return this;
        }

        public Builder password(String v) {
            s.password = v;
            return this;
        }

        public Builder role(String v) {
            s.role = v;
            return this;
        }

        public Student build() {
            return s;
        }
    }
}
