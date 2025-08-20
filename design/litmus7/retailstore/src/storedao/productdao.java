package storedao;

import storedto.Product;
import storedto.Electronics;
import storedto.Clothing;

import exception.retailexception;


public class productdao {
    public void addProduct(Product product) throws retailexception {
        try {
            //Open file
            //Write product details in CSV
            //Close file

        } catch (Exception e) {
            throw new retailexception("Error adding product", e);
        }
    }


    public List<Product> getAllProducts() throws retailexception {

        try{
            //Read CSV file
            //Map CSV data to Product objects
            //Return list of products

        } catch (Exception e) {
            throw new retailexception("Error fetching products", e);
        }

            return null; // Placeholder return, implement actual logic

    }

    public List<Product> getAllProductsByCategory(String category) throws retailexception {

        try{
            //Read CSV file
            //Map CSV data to Product objects
            //Filter products by category
            //Return list of products

        } catch (Exception e) {
            throw new retailexception("Error fetching products by category", e);
        }

        return null; // Placeholder return, implement actual logic

    }
}