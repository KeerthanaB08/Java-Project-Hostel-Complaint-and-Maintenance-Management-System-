
package com.hostel.complaint.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "wardens")
public class Warden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "warden_id", nullable = false, unique = true, length = 50)
    private String wardenId;

    @Column(name = "warden_name", nullable = false, length = 100)
    private String wardenName;

    @Column(name = "floor", nullable = false, length = 30)
    private String floor;

    @Column(name = "email", length = 150)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false, length = 20)
    private String role = "WARDEN";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }

        if (role == null) {
            role = "WARDEN";
        }
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getWardenId() {
        return wardenId;
    }

    public String getWardenName() {
        return wardenName;
    }

    public String getFloor() {
        return floor;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setWardenId(String wardenId) {
        this.wardenId = wardenId;
    }

    public void setWardenName(String wardenName) {
        this.wardenName = wardenName;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // Builder
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private final Warden w = new Warden();

        public Builder wardenId(String v) {
            w.wardenId = v;
            return this;
        }

        public Builder wardenName(String v) {
            w.wardenName = v;
            return this;
        }

        public Builder floor(String v) {
            w.floor = v;
            return this;
        }

        public Builder email(String v) {
            w.email = v;
            return this;
        }

        public Builder password(String v) {
            w.password = v;
            return this;
        }

        public Builder role(String v) {
            w.role = v;
            return this;
        }

        public Warden build() {
            return w;
        }
    }
}
