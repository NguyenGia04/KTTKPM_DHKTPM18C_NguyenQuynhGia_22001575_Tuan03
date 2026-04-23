package exercise04_library_system;

import exercise04_library_system.models.Book;
import exercise04_library_system.patterns.*;
import exercise04_library_system.services.BookFactory;
import exercise04_library_system.services.Library;
import java.util.List;

public class LibraryDemo {
    public static void main(String[] args) {
        // 1. Singleton: Lấy instance duy nhất của Library
        Library library = Library.getInstance();

        // 4. Observer: Đăng ký người dùng nhận thông báo
        User user1 = new User("Quỳnh Gia");
        User user2 = new User("Nhân viên Thủ thư");
        library.attach(user1);
        library.attach(user2);

        // 2. Factory Method: Thêm sách các loại khác nhau
        System.out.println("--- Thêm sách mới vào thư viện ---");
        library.addBook(BookFactory.createBook("paper", "Chiến tranh và Hòa bình", "Leo Tolstoy", "Kinh điển"));
        library.addBook(BookFactory.createBook("electronic", "Clean Code", "Robert C. Martin", "Lập trình"));
        library.addBook(BookFactory.createBook("audio", "Đắc Nhân Tâm", "Dale Carnegie", "Kỹ năng sống"));

        // 3. Strategy: Tìm kiếm sách
        System.out.println("\n--- Tìm kiếm sách theo Tên (Chiến tranh) ---");
        library.setSearchStrategy(new SearchByTitle());
        printResults(library.search("Chiến tranh"));

        System.out.println("\n--- Tìm kiếm sách theo Tác giả (Robert) ---");
        library.setSearchStrategy(new SearchByAuthor());
        printResults(library.search("Robert"));

        System.out.println("\n--- Tìm kiếm sách theo Thể loại (Kỹ năng) ---");
        library.setSearchStrategy(new SearchByGenre());
        printResults(library.search("Kỹ năng sống"));

        // 5. Decorator: Mượn sách với các tính năng bổ sung
        System.out.println("\n--- Thực hiện mượn sách ---");
        Borrowable myBorrow = new SimpleBorrow("Clean Code");
        System.out.println(myBorrow.borrow());

        // Mượn với gia hạn
        Borrowable extendedBorrow = new LoanExtension(new SimpleBorrow("Chiến tranh và Hòa bình"));
        System.out.println(extendedBorrow.borrow());

        // Mượn với phiên bản đặc biệt và gia hạn
        Borrowable premiumBorrow = new SpecialEdition(new LoanExtension(new SimpleBorrow("Đắc Nhân Tâm")));
        System.out.println(premiumBorrow.borrow());
    }

    private static void printResults(List<Book> results) {
        if (results.isEmpty()) {
            System.out.println("Không tìm thấy kết quả.");
        } else {
            for (Book book : results) {
                book.displayInfo();
            }
        }
    }
}
