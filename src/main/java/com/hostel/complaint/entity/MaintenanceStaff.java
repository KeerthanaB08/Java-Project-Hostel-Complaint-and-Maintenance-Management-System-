package com.hostel.complaint.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "maintenance_staff")
public class MaintenanceStaff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "staff_id", nullable = false, unique = true, length = 50)
    private String staffId;

    @Column(name = "staff_name", nullable = false, length = 100)
    private String staffName;

    @Column(name = "email", length = 150)
    private String email;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false, length = 20)
    private String role = "STAFF";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "assignedStaff", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Complaint> complaints;

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) createdAt = LocalDateTime.now();
        if (role == null) role = "STAFF";
    }

    // Getters
    public Long getId() { return id; }
    public String getStaffId() { return staffId; }
    public String getStaffName() { return staffName; }
    public String getEmail() { return email; }
    public String getCategory() { return category; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<Complaint> getComplaints() { return complaints; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public void setStaffName(String staffName) { this.staffName = staffName; }
    public void setEmail(String email) { this.email = email; }
    public void setCategory(String category) { this.category = category; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setComplaints(List<Complaint> complaints) { this.complaints = complaints; }

    // Builder
    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final MaintenanceStaff s = new MaintenanceStaff();
        public Builder staffId(String v)   { s.staffId   = v; return this; }
        public Builder staffName(String v) { s.staffName = v; return this; }
        public Builder email(String v)     { s.email     = v; return this; }
        public Builder category(String v)  { s.category  = v; return this; }
        public Builder password(String v)  { s.password  = v; return this; }
        public Builder role(String v)      { s.role      = v; return this; }
        public MaintenanceStaff build()    { return s; }
    }
}
