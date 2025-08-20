package storecontroller;

import exception.retailexception;
import java.util.List;
import storedto.Product;
import storeservice.productservice;


public class productcontroller {
    productservice service = new productservice();

    public void addProduct(Product product) throws retailexception {
        service.addProduct(product);
    }

    public void viewAllProducts() throws retailexception {
        List<Product> products = service.getAllProducts();
        //print products
    }

    public void viewProductsByCategory(String category) throws retailexception {
        List<Product> products = service.getProductsByCategory(category);
        //print products
    }

    public void sortAndViewProducts(String sortType) throws retailexception {
        List<Product> products = service.getAllProducts();
        //Call the right sort method based on sortType
        //Print sorted products
        
    }

    }