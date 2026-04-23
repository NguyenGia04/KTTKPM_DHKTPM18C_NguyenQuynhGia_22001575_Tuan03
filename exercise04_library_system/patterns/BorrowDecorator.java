package exercise04_library_system.patterns;

public abstract class BorrowDecorator implements Borrowable {
    protected Borrowable decoratedBorrow;

    public BorrowDecorator(Borrowable borrowable) {
        this.decoratedBorrow = borrowable;
    }

    @Override
    public String borrow() {
        return decoratedBorrow.borrow();
    }
}
