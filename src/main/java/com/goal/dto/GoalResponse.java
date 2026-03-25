package com.goal.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class GoalResponse {
    private Long id;
    private String title;
    private String description;
    private String category;
    private String priority;
    private String status;
    private Integer progress;
    private LocalDate targetDate;
    private LocalDateTime completedAt;
    private String notes;
    private String username;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean overdue;

    public GoalResponse() {}

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public Integer getProgress() { return progress; }
    public LocalDate getTargetDate() { return targetDate; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public String getNotes() { return notes; }
    public String getUsername() { return username; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public boolean isOverdue() { return overdue; }

    public void setId(Long v) { this.id = v; }
    public void setTitle(String v) { this.title = v; }
    public void setDescription(String v) { this.description = v; }
    public void setCategory(String v) { this.category = v; }
    public void setPriority(String v) { this.priority = v; }
    public void setStatus(String v) { this.status = v; }
    public void setProgress(Integer v) { this.progress = v; }
    public void setTargetDate(LocalDate v) { this.targetDate = v; }
    public void setCompletedAt(LocalDateTime v) { this.completedAt = v; }
    public void setNotes(String v) { this.notes = v; }
    public void setUsername(String v) { this.username = v; }
    public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }
    public void setUpdatedAt(LocalDateTime v) { this.updatedAt = v; }
    public void setOverdue(boolean v) { this.overdue = v; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final GoalResponse r = new GoalResponse();
        public Builder id(Long v) { r.id = v; return this; }
        public Builder title(String v) { r.title = v; return this; }
        public Builder description(String v) { r.description = v; return this; }
        public Builder category(String v) { r.category = v; return this; }
        public Builder priority(String v) { r.priority = v; return this; }
        public Builder status(String v) { r.status = v; return this; }
        public Builder progress(Integer v) { r.progress = v; return this; }
        public Builder targetDate(LocalDate v) { r.targetDate = v; return this; }
        public Builder completedAt(LocalDateTime v) { r.completedAt = v; return this; }
        public Builder notes(String v) { r.notes = v; return this; }
        public Builder username(String v) { r.username = v; return this; }
        public Builder createdAt(LocalDateTime v) { r.createdAt = v; return this; }
        public Builder updatedAt(LocalDateTime v) { r.updatedAt = v; return this; }
        public Builder overdue(boolean v) { r.overdue = v; return this; }
        public GoalResponse build() { return r; }
    }
}
