package exercise02_observer.task;

public class TeamMember implements TeamMemberObserver {
    private String name;

    public TeamMember(String name) {
        this.name = name;
    }

    @Override
    public void onTaskStatusChanged(String taskTitle, String newStatus) {
        System.out.println("Thông báo cho " + name + ": Trạng thái công việc '" + taskTitle + "' đã đổi thành: " + newStatus);
    }
}
