package exercise02_observer.task;

public interface TaskSubject {
    void addObserver(TeamMemberObserver observer);
    void removeObserver(TeamMemberObserver observer);
    void notifyObservers();
}
