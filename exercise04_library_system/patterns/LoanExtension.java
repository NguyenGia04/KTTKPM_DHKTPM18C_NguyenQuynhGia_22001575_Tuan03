package exercise04_library_system.patterns;

public class LoanExtension extends BorrowDecorator {
    public LoanExtension(Borrowable borrowable) {
        super(borrowable);
    }

    @Override
    public String borrow() {
        return super.borrow() + " (Đã gia hạn thêm 7 ngày)";
    }
}
