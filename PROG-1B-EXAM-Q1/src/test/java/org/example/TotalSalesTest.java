package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class TotalSalesTest {

    int[][] sampleData = {
            {300, 150, 700},
            {250, 200, 600}
    };

    ProductSales ps = new ProductSales();

    @Test
    public void testTotalSales() {
        // Total sales = 300 + 150 + 700 + 250 + 200 + 600 = 2200
        int expectedTotal = 2200;
        assertEquals(expectedTotal, ps.TotalSales(sampleData));
    }
}
