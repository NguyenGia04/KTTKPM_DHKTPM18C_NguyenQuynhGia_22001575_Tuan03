package exercise04_library_system.models;

public class EBook extends Book {
    public EBook(String title, String author, String genre) {
        super(title, author, genre);
    }

    @Override
    public void displayInfo() {
        System.out.println("[Sách Điện Tử] " + title + " - " + author + " (" + genre + ")");
    }
}
