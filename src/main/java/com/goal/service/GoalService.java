package com.goal.service;

import com.goal.dto.GoalRequest;
import com.goal.dto.GoalResponse;
import com.goal.dto.MessageResponse;
import com.goal.dto.StatsResponse;
import com.goal.model.Goal;
import com.goal.model.User;
import com.goal.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GoalService {

    @Autowired private GoalRepository goalRepository;
    @Autowired private AuthService authService;

    @Transactional
    public GoalResponse createGoal(GoalRequest request, String username) {
        User user = authService.getByUsername(username);

        Goal goal = Goal.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .category(request.getCategory() != null
                        ? Goal.Category.valueOf(request.getCategory()) : Goal.Category.PERSONAL)
                .priority(request.getPriority() != null
                        ? Goal.Priority.valueOf(request.getPriority()) : Goal.Priority.MEDIUM)
                .status(Goal.Status.NOT_STARTED)
                .progress(request.getProgress() != null ? request.getProgress() : 0)
                .targetDate(request.getTargetDate())
                .notes(request.getNotes())
                .user(user)
                .build();

        return toResponse(goalRepository.save(goal));
    }

    public List<GoalResponse> getMyGoals(String username) {
        User user = authService.getByUsername(username);
        return goalRepository.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public GoalResponse getGoalById(Long id, String username) {
        User user = authService.getByUsername(username);
        Goal goal = goalRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new RuntimeException("Goal not found"));
        return toResponse(goal);
    }

    @Transactional
    public GoalResponse updateGoal(Long id, GoalRequest request, String username) {
        User user = authService.getByUsername(username);
        Goal goal = goalRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new RuntimeException("Goal not found"));

        if (request.getTitle() != null) goal.setTitle(request.getTitle());
        if (request.getDescription() != null) goal.setDescription(request.getDescription());
        if (request.getCategory() != null) goal.setCategory(Goal.Category.valueOf(request.getCategory()));
        if (request.getPriority() != null) goal.setPriority(Goal.Priority.valueOf(request.getPriority()));
        if (request.getTargetDate() != null) goal.setTargetDate(request.getTargetDate());
        if (request.getNotes() != null) goal.setNotes(request.getNotes());

        if (request.getProgress() != null) {
            goal.setProgress(request.getProgress());
            // Auto-complete if 100%
            if (request.getProgress() == 100 && goal.getStatus() != Goal.Status.COMPLETED) {
                goal.setStatus(Goal.Status.COMPLETED);
                goal.setCompletedAt(LocalDateTime.now());
            }
        }

        if (request.getStatus() != null) {
            Goal.Status newStatus = Goal.Status.valueOf(request.getStatus());
            goal.setStatus(newStatus);
            if (newStatus == Goal.Status.COMPLETED && goal.getCompletedAt() == null) {
                goal.setCompletedAt(LocalDateTime.now());
                goal.setProgress(100);
            }
        }

        return toResponse(goalRepository.save(goal));
    }

    @Transactional
    public MessageResponse deleteGoal(Long id, String username) {
        User user = authService.getByUsername(username);
        Goal goal = goalRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new RuntimeException("Goal not found"));
        goalRepository.delete(goal);
        return new MessageResponse("Goal deleted successfully");
    }

    @Transactional
    public GoalResponse updateProgress(Long id, int progress, String username) {
        User user = authService.getByUsername(username);
        Goal goal = goalRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new RuntimeException("Goal not found"));

        goal.setProgress(Math.min(100, Math.max(0, progress)));

        if (goal.getProgress() == 100) {
            goal.setStatus(Goal.Status.COMPLETED);
            goal.setCompletedAt(LocalDateTime.now());
        } else if (goal.getStatus() == Goal.Status.NOT_STARTED && progress > 0) {
            goal.setStatus(Goal.Status.IN_PROGRESS);
        }

        return toResponse(goalRepository.save(goal));
    }

    public StatsResponse getStats(String username) {
        User user = authService.getByUsername(username);
        Long uid = user.getId();

        long total = goalRepository.countByUserId(uid);
        long notStarted = goalRepository.countByUserIdAndStatus(uid, Goal.Status.NOT_STARTED);
        long inProgress = goalRepository.countByUserIdAndStatus(uid, Goal.Status.IN_PROGRESS);
        long completed = goalRepository.countByUserIdAndStatus(uid, Goal.Status.COMPLETED);
        long onHold = goalRepository.countByUserIdAndStatus(uid, Goal.Status.ON_HOLD);
        long cancelled = goalRepository.countByUserIdAndStatus(uid, Goal.Status.CANCELLED);
        long overdue = goalRepository.findOverdueGoals(uid, LocalDate.now()).size();
        Double avg = goalRepository.avgProgressByUserId(uid);

        return StatsResponse.builder()
                .totalGoals(total).notStarted(notStarted).inProgress(inProgress)
                .completed(completed).onHold(onHold).cancelled(cancelled)
                .overdue(overdue).avgProgress(avg != null ? Math.round(avg) : 0)
                .build();
    }

    public List<GoalResponse> getOverdueGoals(String username) {
        User user = authService.getByUsername(username);
        return goalRepository.findOverdueGoals(user.getId(), LocalDate.now())
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<GoalResponse> getUpcomingGoals(String username) {
        User user = authService.getByUsername(username);
        LocalDate today = LocalDate.now();
        return goalRepository.findUpcomingGoals(user.getId(), today, today.plusDays(7))
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    // ── Helper ──
    private GoalResponse toResponse(Goal g) {
        boolean overdue = g.getTargetDate() != null
                && g.getTargetDate().isBefore(LocalDate.now())
                && g.getStatus() != Goal.Status.COMPLETED
                && g.getStatus() != Goal.Status.CANCELLED;

        return GoalResponse.builder()
                .id(g.getId()).title(g.getTitle()).description(g.getDescription())
                .category(g.getCategory().name()).priority(g.getPriority().name())
                .status(g.getStatus().name()).progress(g.getProgress())
                .targetDate(g.getTargetDate()).completedAt(g.getCompletedAt())
                .notes(g.getNotes()).username(g.getUser().getUsername())
                .createdAt(g.getCreatedAt()).updatedAt(g.getUpdatedAt())
                .overdue(overdue)
                .build();
    }
}
