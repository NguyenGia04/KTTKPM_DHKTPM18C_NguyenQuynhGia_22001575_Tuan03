package exercise02_observer.stock;

public interface Observer {
    void update(String symbol, double price);
}
