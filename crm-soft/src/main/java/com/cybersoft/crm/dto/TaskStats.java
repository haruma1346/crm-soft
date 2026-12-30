package com.cybersoft.crm.dto;

public class TaskStats {
    private long total;
    private long notStarted;
    private long inProgress;
    private long completed;
    private int notStartedPercent;
    private int inProgressPercent;
    private int completedPercent;

    public TaskStats() {}

    public TaskStats(long total, long notStarted, long inProgress, long completed) {
        this.total = total;
        this.notStarted = notStarted;
        this.inProgress = inProgress;
        this.completed = completed;
        if (total > 0) {
            this.notStartedPercent = (int) Math.round(notStarted * 100.0 / total);
            this.inProgressPercent = (int) Math.round(inProgress * 100.0 / total);
            this.completedPercent = (int) Math.round(completed * 100.0 / total);
        }
    }

    public long getTotal() { return total; }
    public void setTotal(long total) { this.total = total; }
    public long getNotStarted() { return notStarted; }
    public void setNotStarted(long notStarted) { this.notStarted = notStarted; }
    public long getInProgress() { return inProgress; }
    public void setInProgress(long inProgress) { this.inProgress = inProgress; }
    public long getCompleted() { return completed; }
    public void setCompleted(long completed) { this.completed = completed; }
    public int getNotStartedPercent() { return notStartedPercent; }
    public void setNotStartedPercent(int notStartedPercent) { this.notStartedPercent = notStartedPercent; }
    public int getInProgressPercent() { return inProgressPercent; }
    public void setInProgressPercent(int inProgressPercent) { this.inProgressPercent = inProgressPercent; }
    public int getCompletedPercent() { return completedPercent; }
    public void setCompletedPercent(int completedPercent) { this.completedPercent = completedPercent; }
}
