package exercise04_library_system.patterns;

import exercise04_library_system.models.Book;
import java.util.ArrayList;
import java.util.List;

public class SearchByGenre implements SearchStrategy {
    @Override
    public List<Book> search(List<Book> books, String query) {
        List<Book> results = new ArrayList<>();
        for (Book book : books) {
            if (book.getGenre().toLowerCase().contains(query.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }
}
