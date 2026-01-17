package com.pm.niraj;

public class ManagerCLI {
    public static void main(String[] args) {
        Company company = new Company("TechCorp");
        Product laptop = new Product("Laptop", 999.99);
        company.addProduct(laptop);
        Product phone = new Product("Smartphone", 499.99);
        company.addProduct(phone);
        Product tablet = new Product("Tablet", 299.99);
        company.addProduct(tablet);
        User alice = new User("Alice");
        User bob = new User("Bob");
        company.addUser(alice);
        company.addUser(bob);



        System.out.println("Welcome to the Manager CLI");
        System.out.println("Enter 1 to display company details");
        System.out.println("Enter 2 to create an order");

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int choice = scanner.nextInt();
        if (choice == 1) {
            System.out.println(company.getCompanyDetails());
        }
        else if (choice == 2) {
            System.out.println("Enter name of user: ");
            String userName = scanner.next();

            User user = company.findUser(userName);
            Order order = new Order(1); // To be added feature next Sprint Auto generate ID

            System.out.println("Select products: Enter -1 to exit");
            System.out.println(company.getCompanyDetails());

            //
            // Add products to the order in loop...

            // - 1 Exit

            company.createOrder(order);
            System.out.println("Order created successfully for " + userName);
        }
    }
}
