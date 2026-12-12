
package com.hostel.complaint.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "admin_users")
public class AdminUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(name = "name", nullable = false, length = 100)
    private String adminName;

    @Column(name = "email", length = 150)
    private String email;

    @Column(nullable = false, length = 20)
    private String role = "ADMIN";

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        if (role == null) {
            role = "ADMIN";
        }

        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    // Getters
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getAdminName() { return adminName; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setAdminName(String adminName) { this.adminName = adminName; }
    public void setEmail(String email) { this.email = email; }
    public void setRole(String role) { this.role = role; }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // Builder
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final AdminUser a = new AdminUser();

        public Builder username(String v) {
            a.username = v;
            return this;
        }

        public Builder password(String v) {
            a.password = v;
            return this;
        }

        public Builder adminName(String v) {
            a.adminName = v;
            return this;
        }

        public Builder email(String v) {
            a.email = v;
            return this;
        }

        public Builder role(String v) {
            a.role = v;
            return this;
        }

        public AdminUser build() {
            return a;
        }
    }
}
