package exercise02_observer.stock;

public class Investor implements Observer {
    private String name;

    public Investor(String name) {
        this.name = name;
    }

    @Override
    public void update(String symbol, double price) {
        System.out.println("Thông báo cho " + name + ": Giá cổ phiếu " + symbol + " đã thay đổi thành " + price);
    }
}
