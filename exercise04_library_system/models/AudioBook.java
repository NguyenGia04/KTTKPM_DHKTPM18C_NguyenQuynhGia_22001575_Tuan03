package exercise04_library_system.models;

public class AudioBook extends Book {
    public AudioBook(String title, String author, String genre) {
        super(title, author, genre);
    }

    @Override
    public void displayInfo() {
        System.out.println("[Sách Nói] " + title + " - " + author + " (" + genre + ")");
    }
}
