package com.retailmind.algorithms;

import com.retailmind.models.Product;
import java.util.List;

public class SalesReport {

    public static void generate(List<Product> products, int[] salesData) {
        if (products == null || products.isEmpty()) {
            System.out.println("  No products available for report.");
            return;
        }

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║              RETAILMIND SALES REPORT             ║");
        System.out.println("╠══════════════════════════════════════════════════╣");

        // ── Inventory Summary ──────────────────────────────────────────────────
        double totalValue = products.stream().mapToDouble(p -> p.getPrice() * p.getStock()).sum();
        int    totalUnits = products.stream().mapToInt(Product::getStock).sum();

        Product cheapest  = products.stream().min((a, b) -> Double.compare(a.getPrice(), b.getPrice())).orElse(null);
        Product priciest  = products.stream().max((a, b) -> Double.compare(a.getPrice(), b.getPrice())).orElse(null);
        Product mostStock = products.stream().max((a, b) -> Integer.compare(a.getStock(), b.getStock())).orElse(null);
        Product leastStock= products.stream().min((a, b) -> Integer.compare(a.getStock(), b.getStock())).orElse(null);
        double  avgPrice  = products.stream().mapToDouble(Product::getPrice).average().orElse(0);

        System.out.printf("║  Total Products    : %-28d║%n", products.size());
        System.out.printf("║  Total Units       : %-28d║%n", totalUnits);
        System.out.printf("║  Total Stock Value : ₹%-27.2f║%n", totalValue);
        System.out.printf("║  Avg Product Price : ₹%-27.2f║%n", avgPrice);
        System.out.println("╠══════════════════════════════════════════════════╣");

        System.out.println("║  PRICE INSIGHTS                                  ║");
        if (cheapest != null)
            System.out.printf("║  Lowest  Price : %-33s║%n",
                String.format("%-15s ₹%.2f", cheapest.getName(), cheapest.getPrice()));
        if (priciest != null)
            System.out.printf("║  Highest Price : %-33s║%n",
                String.format("%-15s ₹%.2f", priciest.getName(), priciest.getPrice()));

        System.out.println("╠══════════════════════════════════════════════════╣");
        System.out.println("║  STOCK INSIGHTS                                  ║");
        if (mostStock != null)
            System.out.printf("║  Most  Stock   : %-33s║%n",
                String.format("%-15s %d units", mostStock.getName(), mostStock.getStock()));
        if (leastStock != null)
            System.out.printf("║  Least Stock   : %-33s║%n",
                String.format("%-15s %d units", leastStock.getName(), leastStock.getStock()));

        // ── Sales Data Stats ───────────────────────────────────────────────────
        if (salesData != null && salesData.length > 0) {
            int    min = salesData[0], max = salesData[0], sum = 0;
            for (int s : salesData) { if (s < min) min = s; if (s > max) max = s; sum += s; }
            double avg = (double) sum / salesData.length;

            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.println("║  SALES DATA STATISTICS                           ║");
            System.out.printf("║  Entries   : %-36d║%n", salesData.length);
            System.out.printf("║  Min Sale  : %-36d║%n", min);
            System.out.printf("║  Max Sale  : %-36d║%n", max);
            System.out.printf("║  Total     : %-36d║%n", sum);
            System.out.printf("║  Average   : %-36.2f║%n", avg);
        }

        System.out.println("╚══════════════════════════════════════════════════╝");
    }
}
