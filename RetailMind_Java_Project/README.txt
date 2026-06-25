RetailMind Java Project (v2 - Full Update)
==========================================

How to Run in IntelliJ IDEA:
1. Open IntelliJ IDEA
2. Click Open → select RetailMind_Java_Project folder
3. Open src/com/retailmind/Main.java
4. Run Main.java

No Maven required. Pure Java project.

─────────────────────────────────────
Menu Options
─────────────────────────────────────

 1.  View Inventory       - Lists all products sorted by ID (AVL In-Order)
 2.  Add Product          - Insert a new product into the AVL tree
 3.  Search by ID         - O(log n) lookup by product ID
 4.  Delete by ID         - Remove product and auto-rebalance AVL tree
 5.  Sort Sales Demo      - Runs Bubble, Merge, Quick, Heap sort side-by-side
 6.  Update Product       - Edit name, price, or stock (press ENTER to skip)
 7.  Search by Name       - Case-insensitive partial name search
 8.  Sales Report         - Full report: price stats, stock stats, sales min/max/avg
 9.  Apply Discount       - Apply % discount to every product in inventory
10.  Price Extremes       - Shows cheapest and most expensive product instantly

─────────────────────────────────────
Files Changed
─────────────────────────────────────

AVLTree.java
  + searchByName()       - partial/case-insensitive name search
  + update()             - in-place field editing
  + applyDiscount()      - bulk price reduction across whole tree
  + cheapestProduct()    - lowest priced product
  + mostExpensive()      - highest priced product
  + getAllProducts()      - collect all products as a List
  + totalInventoryValue()- sum of price * stock

SalesReport.java (NEW)
  - Generates full console report with price, stock, and sales analytics

Main.java
  - Extended menu to 10 options (+ Exit)
  - All new features wired to menu
