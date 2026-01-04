import java.math.BigDecimal;

public class WashingMachine extends ElectronicsProduct  {
    private int warrantyPeriod;

    public WashingMachine(int warrantyPeriod, int productId, String name, double price) {
        super(productId, name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    public void extendWarrantyPeriod(int extraMonth) {
        if(extraMonth > 0) {
            warrantyPeriod += extraMonth;
            System.out.println("Warranty period extended");
        }
        else {
            System.out.println("Warranty period exceeded");
        }
    }

    @Override
    public void display(){
        super.display();
        System.out.println("Warranty period: " + warrantyPeriod);
    }
}
