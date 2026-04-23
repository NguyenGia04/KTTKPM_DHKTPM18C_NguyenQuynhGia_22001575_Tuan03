package exercise04_library_system.patterns;

public class SpecialEdition extends BorrowDecorator {
    public SpecialEdition(Borrowable borrowable) {
        super(borrowable);
    }

    @Override
    public String borrow() {
        return super.borrow() + " (Phiên bản đặc biệt - Có chữ nổi)";
    }
}
