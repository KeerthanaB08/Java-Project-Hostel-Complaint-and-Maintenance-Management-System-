package com.hostel.complaint.dto;

import jakarta.validation.constraints.*;

public class ComplaintSubmitDto {

    @NotBlank(message = "Please select a category")
    private String category;

    @NotBlank(message = "Please describe your complaint")
    @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
    private String description;

    @NotBlank(message = "Please select a priority")
    private String priority;

    public ComplaintSubmitDto() {}

    // Getters
    public String getCategory()    { return category; }
    public String getDescription() { return description; }
    public String getPriority()    { return priority; }

    // Setters
    public void setCategory(String category)       { this.category    = category; }
    public void setDescription(String description) { this.description = description; }
    public void setPriority(String priority)       { this.priority    = priority; }
}
