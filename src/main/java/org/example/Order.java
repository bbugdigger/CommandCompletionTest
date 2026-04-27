package org.example;

public class Order implements Comparable<Order> {
    private String id;
    private double price;
    private int quantity;
    private double discount;
    private boolean active;

    public Order(String id, double price, int quantity) {
        this.id = id;
        this.price = price;
        this.quantity = quantity;
        this.discount = 0.0;
        this.active = true;
    }

    // Getters
    public String getId() { return id; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public double getDiscount() { return discount; }
    public boolean isActive() { return active; }

    // Setters
    public void setDiscount(double discount) { this.discount = discount; }
    public void setActive(boolean active) { this.active = active; }

    // INTENTIONALLY MISSING: compareTo() -- tests "Implement methods" command
    // INTENTIONALLY MISSING: toString() -- tests "Generate toString" command
    // INTENTIONALLY MISSING: equals() and hashCode() -- tests "Generate equals and hashCode" command
}
