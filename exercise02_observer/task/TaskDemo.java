package exercise02_observer.task;

public class TaskDemo {
    public static void main(String[] args) {
        ProjectTask task = new ProjectTask("Thiết kế UI", "Đang thực hiện");
        
        TeamMember member1 = new TeamMember("Lê Văn C");
        TeamMember member2 = new TeamMember("Phạm Thị D");
        
        task.addObserver(member1);
        task.addObserver(member2);
        
        System.out.println("--- Cập nhật trạng thái công việc ---");
        task.setStatus("Hoàn thành");
        
        task.removeObserver(member1);
        
        System.out.println("\n--- Cập nhật trạng thái công việc mới ---");
        ProjectTask newTask = new ProjectTask("Viết báo cáo", "Chưa bắt đầu");
        newTask.addObserver(member2);
        newTask.setStatus("Đang thực hiện");
    }
}
