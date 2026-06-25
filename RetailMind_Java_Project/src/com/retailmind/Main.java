package com.retailmind;

import com.retailmind.algorithms.SalesReport;
import com.retailmind.algorithms.SortingAlgorithms;
import com.retailmind.datastructures.AVLTree;
import com.retailmind.models.Product;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final AVLTree inventory = new AVLTree();
    private static final Scanner scanner   = new Scanner(System.in);

    // Shared sales demo data
    private static final int[] SALES_DATA = {300, 120, 560, 220, 100, 450, 75, 310};

    public static void main(String[] args) {
        // Seed inventory
        inventory.insert(new Product(101, "Laptop",     55000.0, 10));
        inventory.insert(new Product(102, "Mouse",        500.0, 50));
        inventory.insert(new Product(103, "Keyboard",    1500.0, 25));
        inventory.insert(new Product(104, "Monitor",    12000.0,  8));
        inventory.insert(new Product(105, "Headphones",  3500.0, 15));

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            System.out.println();
            switch (choice) {
                case 1  -> showInventory();
                case 2  -> addProduct();
                case 3  -> searchById();
                case 4  -> deleteProduct();
                case 5  -> sortSalesDemo();
                case 6  -> updateProduct();
                case 7  -> searchByName();
                case 8  -> salesReport();
                case 9  -> applyDiscount();
                case 10 -> priceExtremes();
                case 0  -> { running = false; System.out.println("  Goodbye! Thank you for using RetailMind."); }
                default -> System.out.println("  ✘ Invalid option. Please try again.");
            }
            System.out.println();
        }
        scanner.close();
    }

    // ── Menu ──────────────────────────────────────────────────────────────────
    private static void printMenu() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║         RetailMind Inventory v2        ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║  --- Inventory ---                     ║");
        System.out.println("║  1.  View Inventory (In-Order)         ║");
        System.out.println("║  2.  Add Product                       ║");
        System.out.println("║  3.  Search Product by ID              ║");
        System.out.println("║  4.  Delete Product by ID              ║");
        System.out.println("║  --- New Features ---                  ║");
        System.out.println("║  6.  Update Product Details            ║");
        System.out.println("║  7.  Search Product by Name            ║");
        System.out.println("║  8.  Generate Sales Report             ║");
        System.out.println("║  9.  Apply Discount to All Products    ║");
        System.out.println("║  10. Lowest & Highest Price Product    ║");
        System.out.println("║  --- Analytics ---                     ║");
        System.out.println("║  5.  Sort Sales Data Demo              ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║  0.  Exit                              ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    // ── 1: View Inventory ─────────────────────────────────────────────────────
    private static void showInventory() {
        System.out.println("=== Inventory (sorted by Product ID) ===");
        inventory.inOrder();
    }

    // ── 2: Add Product ────────────────────────────────────────────────────────
    private static void addProduct() {
        System.out.println("=== Add New Product ===");
        int    id    = readInt("  Product ID   : ");
        String name  = readString("  Product Name : ");
        double price = readDouble("  Price (₹)    : ");
        int    stock = readInt("  Stock        : ");
        inventory.insert(new Product(id, name, price, stock));
        System.out.println("  ✔ Product added successfully.");
    }

    // ── 3: Search by ID ───────────────────────────────────────────────────────
    private static void searchById() {
        System.out.println("=== Search Product by ID ===");
        int id = readInt("  Enter Product ID: ");
        Product p = inventory.search(id);
        if (p != null) System.out.println("  Found → " + p);
        else           System.out.println("  ✘ Product with ID " + id + " not found.");
    }

    // ── 4: Delete ─────────────────────────────────────────────────────────────
    private static void deleteProduct() {
        System.out.println("=== Delete Product ===");
        int id = readInt("  Enter Product ID to delete: ");
        Product p = inventory.search(id);
        if (p == null) { System.out.println("  ✘ Product with ID " + id + " not found."); return; }
        inventory.delete(id);
        System.out.println("  ✔ Deleted: " + p);
    }

    // ── 5: Sorting Demo ───────────────────────────────────────────────────────
    private static void sortSalesDemo() {
        System.out.println("=== Sorting Algorithms Demo ===");
        System.out.print("  Original     : "); SortingAlgorithms.printArray(SALES_DATA);

        int[] arr;
        arr = SortingAlgorithms.copyArray(SALES_DATA);
        SortingAlgorithms.bubbleSort(arr);
        System.out.print("  Bubble Sort  : "); SortingAlgorithms.printArray(arr);

        arr = SortingAlgorithms.copyArray(SALES_DATA);
        SortingAlgorithms.mergeSort(arr, 0, arr.length - 1);
        System.out.print("  Merge Sort   : "); SortingAlgorithms.printArray(arr);

        arr = SortingAlgorithms.copyArray(SALES_DATA);
        SortingAlgorithms.quickSort(arr, 0, arr.length - 1);
        System.out.print("  Quick Sort   : "); SortingAlgorithms.printArray(arr);

        arr = SortingAlgorithms.copyArray(SALES_DATA);
        SortingAlgorithms.heapSort(arr);
        System.out.print("  Heap Sort    : "); SortingAlgorithms.printArray(arr);
    }

    // ── 6: Update Product ─────────────────────────────────────────────────────
    private static void updateProduct() {
        System.out.println("=== Update Product ===");
        int id = readInt("  Enter Product ID to update: ");
        Product p = inventory.search(id);
        if (p == null) { System.out.println("  ✘ Product with ID " + id + " not found."); return; }

        System.out.println("  Current: " + p);
        System.out.println("  (Press ENTER to keep current value)");

        System.out.print("  New Name  [" + p.getName()  + "]: ");
        String name  = scanner.nextLine().trim();

        System.out.print("  New Price [" + p.getPrice() + "]: ");
        String priceStr = scanner.nextLine().trim();
        double price = priceStr.isEmpty() ? -1 : Double.parseDouble(priceStr);

        System.out.print("  New Stock [" + p.getStock() + "]: ");
        String stockStr = scanner.nextLine().trim();
        int stock = stockStr.isEmpty() ? -1 : Integer.parseInt(stockStr);

        inventory.update(id, name, price, stock);
        System.out.println("  ✔ Updated: " + inventory.search(id));
    }

    // ── 7: Search by Name ─────────────────────────────────────────────────────
    private static void searchByName() {
        System.out.println("=== Search Product by Name ===");
        String kw = readString("  Enter name keyword: ");
        List<Product> results = inventory.searchByName(kw);
        if (results.isEmpty()) {
            System.out.println("  ✘ No products found matching \"" + kw + "\".");
        } else {
            System.out.println("  Found " + results.size() + " result(s):");
            results.forEach(p -> System.out.println("  → " + p));
        }
    }

    // ── 8: Sales Report ───────────────────────────────────────────────────────
    private static void salesReport() {
        SalesReport.generate(inventory.getAllProducts(), SALES_DATA);
    }

    // ── 9: Apply Discount ─────────────────────────────────────────────────────
    private static void applyDiscount() {
        System.out.println("=== Apply Discount to All Products ===");
        double pct = readDouble("  Enter discount percentage (e.g. 10 for 10%): ");
        if (pct <= 0 || pct >= 100) { System.out.println("  ✘ Invalid percentage. Must be between 1 and 99."); return; }
        System.out.println("  Prices BEFORE discount:");
        inventory.inOrder();
        inventory.applyDiscount(pct);
        System.out.printf("%n  ✔ %.0f%% discount applied!%n", pct);
        System.out.println("  Prices AFTER discount:");
        inventory.inOrder();
    }

    // ── 10: Price Extremes ────────────────────────────────────────────────────
    private static void priceExtremes() {
        System.out.println("=== Lowest & Highest Priced Products ===");
        if (inventory.isEmpty()) { System.out.println("  Inventory is empty."); return; }

        Product cheapest = inventory.cheapestProduct();
        Product priciest = inventory.mostExpensive();

        System.out.println("  💰 Lowest  Price → " + cheapest);
        System.out.println("  💎 Highest Price → " + priciest);
    }

    // ── Input Helpers ─────────────────────────────────────────────────────────
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("  Please enter a valid integer."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("  Please enter a valid number."); }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
