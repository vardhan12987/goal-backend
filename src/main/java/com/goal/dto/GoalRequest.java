package com.goal.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class GoalRequest {
    @NotBlank
    @Size(min = 3, max = 100)
    private String title;

    private String description;
    private String category;
    private String priority;
    private String status;

    @Min(0) @Max(100)
    private Integer progress;

    private LocalDate targetDate;
    private String notes;

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public Integer getProgress() { return progress; }
    public LocalDate getTargetDate() { return targetDate; }
    public String getNotes() { return notes; }

    public void setTitle(String v) { this.title = v; }
    public void setDescription(String v) { this.description = v; }
    public void setCategory(String v) { this.category = v; }
    public void setPriority(String v) { this.priority = v; }
    public void setStatus(String v) { this.status = v; }
    public void setProgress(Integer v) { this.progress = v; }
    public void setTargetDate(LocalDate v) { this.targetDate = v; }
    public void setNotes(String v) { this.notes = v; }
}
