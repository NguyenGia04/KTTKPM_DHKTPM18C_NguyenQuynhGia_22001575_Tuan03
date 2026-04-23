package exercise02_observer.stock;

public class StockDemo {
    public static void main(String[] args) {
        Stock apple = new Stock("AAPL", 150.0);
        
        Investor investor1 = new Investor("Nguyễn Văn A");
        Investor investor2 = new Investor("Trần Thị B");
        
        apple.attach(investor1);
        apple.attach(investor2);
        
        System.out.println("--- Cập nhật giá cổ phiếu Apple ---");
        apple.setPrice(155.5);
        
        apple.detach(investor1);
        
        System.out.println("\n--- Cập nhật giá cổ phiếu Apple lần nữa ---");
        apple.setPrice(160.0);
    }
}
