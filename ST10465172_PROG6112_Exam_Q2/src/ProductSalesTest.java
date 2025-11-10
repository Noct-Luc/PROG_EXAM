import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductSalesTest {

    private ProductSales productSales;

    @BeforeEach
    void setUp() {
        productSales = new ProductSales();
    }

    @Test
    void testGetOverSalesLimit() {
        int overSales = productSales.GetOverSalesLimit();

        assertEquals(2, overSales, "There should be 2 sales over the sales limit.");
    }

    @Test
    void testGetUnderSalesLimit() {
        int underSales = productSales.GetUnderSalesLimit();
        assertEquals(4, underSales, "There should be 4 sales under the sales limit.");
    }
}