package exercise04_library_system.patterns;

import exercise04_library_system.models.Book;
import java.util.List;

public interface SearchStrategy {
    List<Book> search(List<Book> books, String query);
}
