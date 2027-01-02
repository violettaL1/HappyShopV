package ci553.happyshop.catalogue;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class handles the testing for the Trolley class.
 * Includes testing of the added sorting and merging duplicate items features.
 */

class TrolleyTest {

    @Test
    void addProduct() {
        Product p1 = new Product("0001", "TV", 269);
        Product p3 = new Product("0003", "Toaster", 19.99);
        Product p5 = new Product("0005", "Camera", 89.99);

        Trolley testtrolley = new Trolley();

        testtrolley.addProduct(p3);
        testtrolley.addProduct(p3);

        testtrolley.addProduct(p5);

        testtrolley.addProduct(p1);
        testtrolley.addProduct(p1);

        testtrolley.addProduct(p3);

        assertEquals(3, testtrolley.getProducts().size()); //checks how many different items in trolley. exptected 3
        assertEquals(2, testtrolley.getProducts().get(0).getOrderedQuantity()); //checks how many ordered of p1. expected 2
        assertEquals(3, testtrolley.getProducts().get(1).getOrderedQuantity()); //checks how many ordered of p3. expected 3
        assertEquals(1, testtrolley.getProducts().get(2).getOrderedQuantity()); //checks how many ordered of p5. expected 1
    }
}