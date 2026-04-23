package exercise04_library_system.services;

import exercise04_library_system.models.Book;
import exercise04_library_system.patterns.Observer;
import exercise04_library_system.patterns.SearchStrategy;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private static Library instance;
    private List<Book> books = new ArrayList<>();
    private List<Observer> observers = new ArrayList<>();
    private SearchStrategy searchStrategy;

    private Library() {}

    public static synchronized Library getInstance() {
        if (instance == null) {
            instance = new Library();
        }
        return instance;
    }

    public void addBook(Book book) {
        books.add(book);
        notifyObservers("Sách mới đã được thêm: " + book.getTitle());
    }

    public void setSearchStrategy(SearchStrategy strategy) {
        this.searchStrategy = strategy;
    }

    public List<Book> search(String query) {
        if (searchStrategy == null) {
            System.out.println("Cảnh báo: Chưa thiết lập chiến lược tìm kiếm!");
            return new ArrayList<>();
        }
        return searchStrategy.search(books, query);
    }

    public void attach(Observer observer) {
        observers.add(observer);
    }

    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}
