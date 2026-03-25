package com.goal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "goals")
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 3, max = 100)
    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category = Category.PERSONAL;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority = Priority.MEDIUM;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.NOT_STARTED;

    // Progress 0-100
    @Column(nullable = false)
    private Integer progress = 0;

    @Column(name = "target_date")
    private LocalDate targetDate;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "notes", length = 2000)
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum Category {
        PERSONAL, HEALTH, CAREER, EDUCATION, FINANCE, FITNESS, SOCIAL, OTHER
    }

    public enum Priority {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    public enum Status {
        NOT_STARTED, IN_PROGRESS, COMPLETED, ON_HOLD, CANCELLED
    }

    public Goal() {}

    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }
    public Priority getPriority() { return priority; }
    public Status getStatus() { return status; }
    public Integer getProgress() { return progress; }
    public LocalDate getTargetDate() { return targetDate; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public String getNotes() { return notes; }
    public User getUser() { return user; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setCategory(Category category) { this.category = category; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public void setStatus(Status status) { this.status = status; }
    public void setProgress(Integer progress) { this.progress = progress; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setUser(User user) { this.user = user; }

    // Builder
    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final Goal g = new Goal();
        public Builder title(String v) { g.title = v; return this; }
        public Builder description(String v) { g.description = v; return this; }
        public Builder category(Category v) { g.category = v; return this; }
        public Builder priority(Priority v) { g.priority = v; return this; }
        public Builder status(Status v) { g.status = v; return this; }
        public Builder progress(Integer v) { g.progress = v; return this; }
        public Builder targetDate(LocalDate v) { g.targetDate = v; return this; }
        public Builder notes(String v) { g.notes = v; return this; }
        public Builder user(User v) { g.user = v; return this; }
        public Goal build() { return g; }
    }
}
