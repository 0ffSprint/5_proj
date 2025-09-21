package org.example;

public class Main {
    public static void main(String[] args) throws ProductNotFoundException {
        Order order = new Order();
        order.setOrderId(101);
        order.setCustomerName("Alice");

        Product laptop = new PhysicalProduct("Laptop", "Dell", 1200, "Georgia", 2.5);
        Product ebook = new DigitalProduct("Ebook", "FJF", 30, "Online", "PDF", "Android");

        order.addProduct(laptop);
        order.addProduct(ebook);

        System.out.println("OrderID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Total: $" + order.getTotalValue());
        System.out.println(order);

        order.removeProduct(ebook);
        System.out.println("\nAfter:");
        System.out.println("Total: $" + order.getTotalValue());
        System.out.println(order);
    }
}
