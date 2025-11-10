package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class ProductSalesTest {

    int[][] sampleData = {
            {300, 150, 700},
            {250, 200, 600}
    };

    ProductSales ps = new ProductSales(sampleData, 500);

    @Test
    public void testTotalSales() {
        assertEquals(2200, ps.GetTotalSales());
    }

    @Test
    public void testAverageSales() {
        double expected = 2200.0 / 6;
        assertEquals(expected, ps.GetAverageSales(), 0.001);
    }

    @Test
    public void testSalesOverLimit() {
        assertEquals(2, ps.GetSalesOverLimit());
    }

    @Test
    public void testSalesUnderLimit() {
        assertEquals(4, ps.GetSalesUnderLimit());
    }

    @Test
    public void testProductsProcessed() {
        assertEquals(2, ps.GetProductsProcessed());
    }
}