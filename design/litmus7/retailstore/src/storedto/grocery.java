package storedto;

public class Clothing extends Product {
    private String size;
    private String material;


    public Clothing(String productId, String productName, String category, double price, String status, String size, String material) {
        super.productId = productId;
        super.productName = productName;
        super.category = category;
        super.price = price;
        super.status = status;
        this.size = size;
        this.material = material;
    }

    // return size and meterial
    
}
