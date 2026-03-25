package com.goal.dto;

public class StatsResponse {
    private long totalGoals;
    private long notStarted;
    private long inProgress;
    private long completed;
    private long onHold;
    private long cancelled;
    private long overdue;
    private double avgProgress;

    public StatsResponse() {}

    public long getTotalGoals() { return totalGoals; }
    public long getNotStarted() { return notStarted; }
    public long getInProgress() { return inProgress; }
    public long getCompleted() { return completed; }
    public long getOnHold() { return onHold; }
    public long getCancelled() { return cancelled; }
    public long getOverdue() { return overdue; }
    public double getAvgProgress() { return avgProgress; }

    public void setTotalGoals(long v) { this.totalGoals = v; }
    public void setNotStarted(long v) { this.notStarted = v; }
    public void setInProgress(long v) { this.inProgress = v; }
    public void setCompleted(long v) { this.completed = v; }
    public void setOnHold(long v) { this.onHold = v; }
    public void setCancelled(long v) { this.cancelled = v; }
    public void setOverdue(long v) { this.overdue = v; }
    public void setAvgProgress(double v) { this.avgProgress = v; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final StatsResponse r = new StatsResponse();
        public Builder totalGoals(long v) { r.totalGoals = v; return this; }
        public Builder notStarted(long v) { r.notStarted = v; return this; }
        public Builder inProgress(long v) { r.inProgress = v; return this; }
        public Builder completed(long v) { r.completed = v; return this; }
        public Builder onHold(long v) { r.onHold = v; return this; }
        public Builder cancelled(long v) { r.cancelled = v; return this; }
        public Builder overdue(long v) { r.overdue = v; return this; }
        public Builder avgProgress(double v) { r.avgProgress = v; return this; }
        public StatsResponse build() { return r; }
    }
}
