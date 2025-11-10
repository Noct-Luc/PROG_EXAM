import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductSalesTest {

    // Test for total sales
    @Test
    void CalculateTotalSale() {
        ProductSales ps = new ProductSales();
        int[][] sales = {{300, 150, 700}, {250, 200, 600}};
        int total = ps.TotalSale(sales);
        assertEquals(2250, total, "Total sales should be 2250");
    }

    // Test for average sales
    @Test
    void AverageSales() {
        ProductSales ps = new ProductSales();
        int[][] sales = {{300, 150, 700}, {250, 200, 600}};
        double average = ps.AverageSales(sales);

        assertEquals(2250.0 / 6, average, "Average sales should be 375.0");
    }
}