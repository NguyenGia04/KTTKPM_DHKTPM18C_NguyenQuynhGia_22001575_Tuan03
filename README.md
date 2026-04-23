# Kiến trúc Thiết kế Phần mềm - Tuần 03

Dự án này chứa các bài tập thực hành về Design Patterns trong môn học KIẾN TRÚC THIẾT KẾ PHẦN MỀM (KTTKPM). Các mẫu thiết kế được triển khai bao gồm: Composite, Observer, Adapter, Singleton, Factory Method, Strategy, và Decorator.

## Thông tin sinh viên
- **Họ và tên:** Nguyễn Quỳnh Gia
- **MSSV:** 22001575
- **Lớp:** DHKTPM18C

---

## 1. Nội dung bài tập

### Bài 1: Composite Design Pattern
- **Mô tả:** Xây dựng hệ thống quản lý thư mục/tập tin và các thành phần giao diện người dùng (UI Components).
- **Cấu trúc:**
  - `FileComponent`: Giao diện chung cho tập tin và thư mục.
  - `LeafFile`: Đại diện cho tập tin (nút lá).
  - `Folder`: Đại diện cho thư mục (nút hỗn hợp), có thể chứa các tập tin hoặc thư mục con khác.
  - Đối với UI: `Button`, `Dialog`, `NavBar` được tổ chức theo mô hình cây.

### Bài 2: Observer Design Pattern
- **Mô tả:** Triển khai cơ chế thông báo cho sự thay đổi giá cổ phiếu và trạng thái công việc.
- **Cấu trúc:**
  - `Stock`: Đối tượng theo dõi (Subject) thay đổi giá và thông báo cho danh sách `Investor` (Observer).
  - `ProjectTask`: Theo dõi trạng thái công việc và thông báo cho `TeamMember`.

### Bài 3: Adapter Design Pattern
- **Mô tả:** Chuyển đổi dữ liệu từ định dạng JSON sang XML để tương thích với hệ thống cũ.
- **Cấu trúc:**
  - `JsonService`: Giao diện yêu cầu dữ liệu định dạng JSON.
  - `XmlSystem`: Hệ thống cũ chỉ hỗ trợ XML.
  - `XmlToJsonAdapter`: Bộ chuyển đổi giúp `JsonService` có thể giao tiếp với `XmlSystem`.

---

## 2. Bài tập tổng hợp: Hệ thống Quản lý Thư viện
Hệ thống này được thiết kế kết hợp 5 Design Patterns khác nhau để đảm bảo tính linh hoạt và dễ mở rộng:

1. **Singleton (Library):** Chỉ tồn tại duy nhất một đối tượng Thư viện trong hệ thống.
2. **Factory Method (BookFactory):** Tạo ra các loại sách khác nhau (Sách giấy, Sách điện tử, Sách nói) mà không cần quan tâm đến logic khởi tạo phức tạp.
3. **Strategy (SearchStrategy):** Cho phép thay đổi linh hoạt các thuật toán tìm kiếm (theo tên, theo tác giả, theo thể loại) tại thời điểm chạy.
4. **Observer (Notification):** Cập nhật tin tức về sách mới hoặc sách quá hạn cho người dùng và nhân viên.
5. **Decorator (Borrowing):** Mở rộng tính năng mượn sách (như gia hạn, phiên bản đặc biệt) mà không cần thay đổi lớp mượn sách cơ bản.

---

## 3. Cách chạy chương trình
Yêu cầu: Máy tính đã cài đặt Java SDK (JDK 8 trở lên).

1. Mở terminal/cmd tại thư mục gốc của dự án.
2. Di chuyển vào từng thư mục bài tập để biên dịch và chạy:
   - Bài 1: `javac -d . exercise01_composite/filesystem/*.java exercise01_composite/uicomponents/*.java` và `java exercise01_composite.filesystem.FileSystemDemo`
   - Bài 2: `javac -d . exercise02_observer/stock/*.java exercise02_observer/task/*.java` và `java exercise02_observer.stock.StockDemo`
   - Bài 3: `javac -d . exercise03_adapter/*.java` và `java exercise03_adapter.AdapterDemo`
   - Bài 4: `javac -d . exercise04_library_system/*.java exercise04_library_system/models/*.java exercise04_library_system/patterns/*.java exercise04_library_system/services/*.java` và `java exercise04_library_system.LibraryDemo`
