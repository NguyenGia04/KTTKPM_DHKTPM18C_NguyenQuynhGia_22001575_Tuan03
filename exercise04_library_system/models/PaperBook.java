package exercise04_library_system.models;

public class PaperBook extends Book {
    public PaperBook(String title, String author, String genre) {
        super(title, author, genre);
    }

    @Override
    public void displayInfo() {
        System.out.println("[Sách Giấy] " + title + " - " + author + " (" + genre + ")");
    }
}
