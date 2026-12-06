package org.example;

public class Main {
    public static void main(String[] args) {
        OrderProcessor processor = new OrderProcessor();

        for (int i = 1; i <= 5; i++) {
            double price = i * 100.0;
            boolean vip = (i % 2 == 0);
            double finalPrice = processor.calculateFinalPrice(price, i, vip);
            System.out.println("Order #" + i + " | VIP: " + vip + " | Final: " + finalPrice);
        }

        System.out.println("Total Revenue: " + processor.getTotalRevenue());

        // Triggers ArithmeticException when b = 0
        int result = processor.divideRisk(100, 0);
        System.out.println("Result: " + result);
    }
}