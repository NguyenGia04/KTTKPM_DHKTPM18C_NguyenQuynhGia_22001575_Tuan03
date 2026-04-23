package exercise04_library_system.patterns;

public class SimpleBorrow implements Borrowable {
    private String bookTitle;

    public SimpleBorrow(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    @Override
    public String borrow() {
        return "Mượn sách: " + bookTitle;
    }
}
