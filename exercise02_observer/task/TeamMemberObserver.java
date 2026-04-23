package exercise02_observer.task;

public interface TeamMemberObserver {
    void onTaskStatusChanged(String taskTitle, String newStatus);
}
