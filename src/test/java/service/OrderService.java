package service;

public class OrderService {
    public double calculateTotal(double total, double discount) {
        if (discount > total) throw new IllegalArgumentException();
        return total - discount;
    }
}
