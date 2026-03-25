package com.goal.repository;

import com.goal.model.Goal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface GoalRepository extends JpaRepository<Goal, Long> {

    List<Goal> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<Goal> findByUserIdAndStatusOrderByPriorityDesc(Long userId, Goal.Status status);

    List<Goal> findByUserIdAndCategoryOrderByCreatedAtDesc(Long userId, Goal.Category category);

    Optional<Goal> findByIdAndUserId(Long id, Long userId);

    long countByUserIdAndStatus(Long userId, Goal.Status status);

    long countByUserId(Long userId);

    @Query("SELECT g FROM Goal g WHERE g.user.id = :userId AND g.targetDate < :today AND g.status NOT IN ('COMPLETED', 'CANCELLED')")
    List<Goal> findOverdueGoals(@Param("userId") Long userId, @Param("today") LocalDate today);

    @Query("SELECT g FROM Goal g WHERE g.user.id = :userId AND g.targetDate BETWEEN :today AND :upcoming")
    List<Goal> findUpcomingGoals(@Param("userId") Long userId, @Param("today") LocalDate today, @Param("upcoming") LocalDate upcoming);

    @Query("SELECT AVG(g.progress) FROM Goal g WHERE g.user.id = :userId AND g.status NOT IN ('CANCELLED')")
    Double avgProgressByUserId(@Param("userId") Long userId);
}
