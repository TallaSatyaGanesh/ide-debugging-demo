package org.example;

public class OrderProcessor {
    private double totalRevenue = 0.0; // Used for Field Watchpoint

    public double calculateFinalPrice(double price, int quantity, boolean isVip) {
        double subtotal = price * quantity;
        if (isVip) {
            subtotal = applyVipDiscount(subtotal);
        }
        totalRevenue += subtotal;
        return subtotal;
    }

    private double applyVipDiscount(double amount) { // Used for Method Breakpoint
        return amount * 0.85;
    }

    public int divideRisk(int a, int b) { // Used for Exception Breakpoint
        return a / b;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }
}