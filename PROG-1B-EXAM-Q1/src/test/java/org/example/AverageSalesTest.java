package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AverageSalesTest {

    int[][] sampleData = {
            {300, 150, 700},
            {250, 200, 600}
    };

    ProductSales ps = new ProductSales();

    @Test
    public void testAverageSales() {
        // Average = total / number of sales = 2200 / 6 = 366.666...
        double expectedAverage = 2200.0 / 6;
        assertEquals(expectedAverage, ps.AverageSales(sampleData), 0.001);
    }
}