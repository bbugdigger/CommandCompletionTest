package org.example;

import java.util.ArrayList;
import java.util.List;

public class OrderProcessor {
    private List<Order> orders = new ArrayList<>();

    public double calculateTotal() {
        double total = 0;
        for (Order order : orders) {
            if (order.getQuantity() > 0) {
                double itemTotal = order.getPrice() * order.getQuantity() * (1 - order.getDiscount());
                total += itemTotal;
            }
        }
        return total;
    }

    public List<Order> filterExpensiveOrders() {
        List<Order> result = new ArrayList<>();
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            if (order.getPrice() * order.getQuantity() > 100) {
                if (order.isActive()) {
                    result.add(order);
                }
            }
        }
        return result;
    }

    public void processOrders() {
        for (Order order : orders) {
            double price = order.getPrice();
            double discount = order.getDiscount();
            double finalPrice = price - (price * discount);
            System.out.println("Processing order: " + order.getId() + " at price " + finalPrice);
            System.out.println("Status: " + (order.isActive() ? "ACTIVE" : "INACTIVE"));
        }
    }

    public void addOrder(Order order) {
        orders.add(order);
    }
}
