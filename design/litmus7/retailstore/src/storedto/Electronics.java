package storedto;

public class Electronics extends Product {
    private String brand;
    private int warrantyMonths;


    public Electronics(String productId, String productName, String category, double price, String status, String brand, int warrantyMonths) {
        super.productId = productId;
        super.productName = productName;
        super.category = category;
        super.price = price;
        super.status = status;
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    // Getters and Setters for brand and warrantyMonths

}
