package exercise02_observer.task;

import java.util.ArrayList;
import java.util.List;

public class ProjectTask implements TaskSubject {
    private String title;
    private String status;
    private List<TeamMemberObserver> observers = new ArrayList<>();

    public ProjectTask(String title, String status) {
        this.title = title;
        this.status = status;
    }

    public void setStatus(String status) {
        this.status = status;
        notifyObservers();
    }

    @Override
    public void addObserver(TeamMemberObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(TeamMemberObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (TeamMemberObserver observer : observers) {
            observer.onTaskStatusChanged(title, status);
        }
    }
}
