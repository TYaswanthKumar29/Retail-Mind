package com.retailmind.datastructures;

import com.retailmind.models.Product;
import java.util.ArrayList;
import java.util.List;

class Node {
    Product product;
    Node left, right;
    int height;

    Node(Product product) {
        this.product = product;
        height = 1;
    }
}

public class AVLTree {

    private Node root;

    private int height(Node n) { return n == null ? 0 : n.height; }
    private int getBalance(Node n) { return n == null ? 0 : height(n.left) - height(n.right); }

    private Node rightRotate(Node y) {
        Node x = y.left, t2 = x.right;
        x.right = y; y.left = t2;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right, t2 = y.left;
        y.left = x; x.right = t2;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }

    private Node balance(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
        int bal = getBalance(node);
        if (bal > 1  && getBalance(node.left)  >= 0) return rightRotate(node);
        if (bal > 1  && getBalance(node.left)  <  0) { node.left  = leftRotate(node.left);  return rightRotate(node); }
        if (bal < -1 && getBalance(node.right) <= 0) return leftRotate(node);
        if (bal < -1 && getBalance(node.right) >  0) { node.right = rightRotate(node.right); return leftRotate(node); }
        return node;
    }

    // ── Insert ────────────────────────────────────────────────────────────────
    public void insert(Product p) { root = insert(root, p); }

    private Node insert(Node node, Product p) {
        if (node == null) return new Node(p);
        if (p.getId() < node.product.getId())      node.left  = insert(node.left,  p);
        else if (p.getId() > node.product.getId()) node.right = insert(node.right, p);
        else { node.product = p; return node; }
        return balance(node);
    }

    // ── Search by ID ──────────────────────────────────────────────────────────
    public Product search(int id) {
        Node r = search(root, id);
        return r == null ? null : r.product;
    }

    private Node search(Node node, int id) {
        if (node == null || node.product.getId() == id) return node;
        return id < node.product.getId() ? search(node.left, id) : search(node.right, id);
    }

    // ── Search by Name (case-insensitive, partial match) ──────────────────────
    public List<Product> searchByName(String keyword) {
        List<Product> results = new ArrayList<>();
        searchByName(root, keyword.toLowerCase(), results);
        return results;
    }

    private void searchByName(Node node, String kw, List<Product> results) {
        if (node == null) return;
        if (node.product.getName().toLowerCase().contains(kw)) results.add(node.product);
        searchByName(node.left,  kw, results);
        searchByName(node.right, kw, results);
    }

    // ── Update Product ────────────────────────────────────────────────────────
    public boolean update(int id, String newName, double newPrice, int newStock) {
        Product p = search(id);
        if (p == null) return false;
        if (!newName.isEmpty())  p.setName(newName);
        if (newPrice >= 0)       p.setPrice(newPrice);
        if (newStock >= 0)       p.setStock(newStock);
        return true;
    }

    // ── Delete ────────────────────────────────────────────────────────────────
    public void delete(int id) { root = delete(root, id); }

    private Node delete(Node node, int id) {
        if (node == null) return null;
        if (id < node.product.getId())      node.left  = delete(node.left,  id);
        else if (id > node.product.getId()) node.right = delete(node.right, id);
        else {
            if (node.left == null)  return node.right;
            if (node.right == null) return node.left;
            Node succ = minNode(node.right);
            node.product = succ.product;
            node.right = delete(node.right, succ.product.getId());
        }
        return balance(node);
    }

    private Node minNode(Node node) {
        while (node.left != null) node = node.left;
        return node;
    }

    private Node maxNode(Node node) {
        while (node.right != null) node = node.right;
        return node;
    }

    // ── Price Extremes ────────────────────────────────────────────────────────
    public Product cheapestProduct()  { return root == null ? null : cheapest(root, root.product); }
    public Product mostExpensive()    { return root == null ? null : mostExp(root, root.product); }

    private Product cheapest(Node node, Product best) {
        if (node == null) return best;
        if (node.product.getPrice() < best.getPrice()) best = node.product;
        best = cheapest(node.left,  best);
        best = cheapest(node.right, best);
        return best;
    }

    private Product mostExp(Node node, Product best) {
        if (node == null) return best;
        if (node.product.getPrice() > best.getPrice()) best = node.product;
        best = mostExp(node.left,  best);
        best = mostExp(node.right, best);
        return best;
    }

    // ── Aggregate helpers ─────────────────────────────────────────────────────
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        collectInOrder(root, list);
        return list;
    }

    private void collectInOrder(Node node, List<Product> list) {
        if (node != null) {
            collectInOrder(node.left,  list);
            list.add(node.product);
            collectInOrder(node.right, list);
        }
    }

    public double totalInventoryValue() {
        return getAllProducts().stream()
               .mapToDouble(p -> p.getPrice() * p.getStock()).sum();
    }

    // ── Apply Discount ────────────────────────────────────────────────────────
    public void applyDiscount(double percent) { applyDiscount(root, percent); }

    private void applyDiscount(Node node, double percent) {
        if (node == null) return;
        double newPrice = node.product.getPrice() * (1 - percent / 100.0);
        node.product.setPrice(Math.round(newPrice * 100.0) / 100.0);
        applyDiscount(node.left,  percent);
        applyDiscount(node.right, percent);
    }

    // ── Traversal ─────────────────────────────────────────────────────────────
    public void inOrder() {
        if (root == null) { System.out.println("  (inventory is empty)"); return; }
        inOrder(root);
    }

    private void inOrder(Node node) {
        if (node != null) {
            inOrder(node.left);
            System.out.println("  " + node.product);
            inOrder(node.right);
        }
    }

    public boolean isEmpty() { return root == null; }
}
