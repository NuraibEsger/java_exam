import java.math.BigDecimal;

public class ElectronicsProduct {
    private int productId;
    private String name;
    private double price;

    public ElectronicsProduct(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public void applyDiscount(double percentage) {
        if (percentage >= 0 && percentage <= 100) {
            double total = (price * percentage) / 100;
            price -= total;
        }
        else {
            System.out.println("Invalid percentage");
        }
    }

    public double getFinalPrice() {
        return price;
    }

    public void display() {
        System.out.println("Product Id: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}
