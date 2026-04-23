package exercise04_library_system.services;

import exercise04_library_system.models.*;

public class BookFactory {
    public static Book createBook(String type, String title, String author, String genre) {
        switch (type.toLowerCase()) {
            case "paper": return new PaperBook(title, author, genre);
            case "electronic": return new EBook(title, author, genre);
            case "audio": return new AudioBook(title, author, genre);
            default: throw new IllegalArgumentException("Loại sách không hợp lệ: " + type);
        }
    }
}
