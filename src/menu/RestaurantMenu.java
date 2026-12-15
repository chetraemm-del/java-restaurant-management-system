package menu;

import model.*;
import service.*;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class RestaurantMenu {

    // Scanner សម្រាប់ទទួល Input ពីអ្នកប្រើ
    private final Scanner scanner;

    // Service ទាំងអស់ដែល Menu ត្រូវការប្រើ
    private final FoodService foodService;
    private final CustomerService customerService;
    private final OrderService orderService;
    private final ReportService reportService;

    // Constructor Injection
    public RestaurantMenu(
            FoodService foodService,
            CustomerService customerService,
            OrderService orderService,
            ReportService reportService
    ) {
        this.scanner = new Scanner(System.in);
        this.foodService = foodService;
        this.customerService = customerService;
        this.orderService = orderService;
        this.reportService = reportService;
    }

    // ចាប់ផ្ដើមកម្មវិធី
    public void start() {

        boolean running = true;

        while (running) {

            displayMainMenu();

            int choice = readInt("Choose option: ");

            switch (choice) {

                case 1 -> manageFoods();

                case 2 -> manageCustomers();

                case 3 -> manageOrders();

                case 4 -> reportService.displaySalesReport();

                case 0 -> {
                    System.out.println("Thank you for using our system!");
                    running = false;
                }

                default -> System.out.println("Invalid option!");
            }
        }
    }

    // បង្ហាញ Main Menu
    private void displayMainMenu() {

        System.out.println("\n========== RESTAURANT MANAGEMENT SYSTEM ==========");
        System.out.println("1. Food Management");
        System.out.println("2. Customer Management");
        System.out.println("3. Order Management");
        System.out.println("4. Sales Reports");
        System.out.println("0. Exit");
        System.out.println("==================================================");
    }

    // ================= FOOD MANAGEMENT =================

    private void manageFoods() {

        boolean running = true;

        while (running) {

            System.out.println("\n========== FOOD MANAGEMENT ==========");
            System.out.println("1. Display All Foods");
            System.out.println("2. Search Food By Name");
            System.out.println("3. Filter Available Foods");
            System.out.println("4. Add Food");
            System.out.println("0. Back");
            System.out.println("=====================================");

            int choice = readInt("Choose option: ");

            switch (choice) {

                case 1 -> foodService.displayAllFoods();

                case 2 -> searchFood();

                case 3 -> displayAvailableFoods();

                case 4 -> addFood();

                case 0 -> running = false;

                default -> System.out.println("Invalid option!");
            }
        }
    }

    // ស្វែងរក Food តាមឈ្មោះ
    private void searchFood() {

        String keyword = readText("Enter food name: ");

        List<Food> results = foodService.searchByName(keyword);

        if (results.isEmpty()) {
            System.out.println("No matching food found!");
            return;
        }

        results.forEach(System.out::println);
    }

    // បង្ហាញ Food ដែលអាចលក់បាន
    private void displayAvailableFoods() {

        foodService.filterFoods(Food::isAvailable)
                .forEach(System.out::println);
    }

    // បន្ថែម Food ថ្មី
    private void addFood() {

        int id = readInt("Enter food ID: ");
        String name = readText("Enter food name: ");
        String category = readText("Enter category: ");
        double price = readDouble("Enter price: ");

        Food food = new Food(id, name, category, price, true);

        foodService.addFood(food);
    }

    // ================= CUSTOMER MANAGEMENT =================

    private void manageCustomers() {

        boolean running = true;

        while (running) {

            System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
            System.out.println("1. Display All Customers");
            System.out.println("2. Search Customer By ID");
            System.out.println("3. Register Customer");
            System.out.println("4. Delete Customer");
            System.out.println("0. Back");
            System.out.println("=========================================");

            int choice = readInt("Choose option: ");

            switch (choice) {

                case 1 -> customerService.displayAllCustomers();

                case 2 -> searchCustomer();

                case 3 -> registerCustomer();

                case 4 -> deleteCustomer();

                case 0 -> running = false;

                default -> System.out.println("Invalid option!");
            }
        }
    }

    // ស្វែងរក Customer តាម ID
    private void searchCustomer() {

        int id = readInt("Enter customer ID: ");

        customerService.findCustomerById(id)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Customer not found!")
                );
    }

    // ចុះឈ្មោះ Customer ថ្មី
    private void registerCustomer() {

        int id = readInt("Enter customer ID: ");
        String name = readText("Enter name: ");
        String phone = readText("Enter phone: ");
        String email = readText("Enter email: ");

        Customer customer = new Customer(id, name, phone, email);

        if (customerService.addCustomer(customer)) {
            System.out.println("Customer registered successfully!");
        } else {
            System.out.println("Customer ID already exists!");
        }
    }

    // លុប Customer
    private void deleteCustomer() {

        int id = readInt("Enter customer ID: ");

        if (customerService.deleteCustomer(id)) {
            System.out.println("Customer deleted successfully!");
        } else {
            System.out.println("Customer not found!");
        }
    }

    // ================= ORDER MANAGEMENT =================

    private void manageOrders() {

        boolean running = true;

        while (running) {

            System.out.println("\n========== ORDER MANAGEMENT ==========");
            System.out.println("1. Create Order");
            System.out.println("2. Add Food To Order");
            System.out.println("3. Remove Food From Order");
            System.out.println("4. Display All Orders");
            System.out.println("5. Display Order Details");
            System.out.println("6. Update Order Status");
            System.out.println("7. Apply Discount");
            System.out.println("0. Back");
            System.out.println("======================================");

            int choice = readInt("Choose option: ");

            switch (choice) {

                case 1 -> createOrder();

                case 2 -> addFoodToOrder();

                case 3 -> removeFoodFromOrder();

                case 4 -> orderService.displayAllOrders();

                case 5 -> displayOrderDetails();

                case 6 -> updateOrderStatus();

                case 7 -> applyDiscount();

                case 0 -> running = false;

                default -> System.out.println("Invalid option!");
            }
        }
    }

    // បង្កើត Order ថ្មី
    private void createOrder() {

        int customerId = readInt("Enter customer ID: ");

        Optional<Order> order = orderService.createOrder(customerId);

        order.ifPresentOrElse(
                createdOrder -> System.out.println(
                        "Order created! Order ID: " + createdOrder.getOrderId()
                ),
                () -> System.out.println("Customer not found!")
        );
    }

    // បន្ថែម Food ទៅក្នុង Order
    private void addFoodToOrder() {

        int orderId = readInt("Enter order ID: ");
        int foodId = readInt("Enter food ID: ");
        int quantity = readInt("Enter quantity: ");

        if (orderService.addFoodToOrder(orderId, foodId, quantity)) {
            System.out.println("Food added to order successfully!");
        } else {
            System.out.println("Unable to add food to order!");
        }
    }

    // ដក Food ចេញពី Order
    private void removeFoodFromOrder() {

        int orderId = readInt("Enter order ID: ");
        int foodId = readInt("Enter food ID: ");

        if (orderService.removeFoodFromOrder(orderId, foodId)) {
            System.out.println("Food removed successfully!");
        } else {
            System.out.println("Unable to remove food!");
        }
    }

    // បង្ហាញព័ត៌មានលម្អិតរបស់ Order
    private void displayOrderDetails() {

        int orderId = readInt("Enter order ID: ");

        orderService.displayOrderDetails(orderId);
    }

    // កែប្រែ Order Status
    private void updateOrderStatus() {

        int orderId = readInt("Enter order ID: ");

        System.out.println("1. PENDING");
        System.out.println("2. PREPARING");
        System.out.println("3. COMPLETED");
        System.out.println("4. CANCELLED");

        int choice = readInt("Choose status: ");

        OrderStatus status;

        switch (choice) {

            case 1 -> status = OrderStatus.PENDING;

            case 2 -> status = OrderStatus.PREPARING;

            case 3 -> status = OrderStatus.COMPLETED;

            case 4 -> status = OrderStatus.CANCELLED;

            default -> {
                System.out.println("Invalid status!");
                return;
            }
        }

        if (orderService.updateOrderStatus(orderId, status)) {
            System.out.println("Order status updated successfully!");
        } else {
            System.out.println("Order not found!");
        }
    }

    // បញ្ចុះតម្លៃលើ Order
    private void applyDiscount() {

        int orderId = readInt("Enter order ID: ");

        // ទទួល Discount ជាភាគរយពីអ្នកប្រើ
        double percentage = readDouble("Enter discount percentage: ");

        // បម្លែងពី Percentage ទៅ Decimal
        double discountRate = percentage / 100.0;

        if (orderService.applyDiscount(orderId, discountRate)) {
            System.out.println("Discount applied successfully!");
        } else {
            System.out.println("Unable to apply discount!");
        }
    }

    // ================= INPUT HELPERS =================

    // ទទួលចំនួនគត់ពីអ្នកប្រើ
    private int readInt(String message) {

        while (true) {

            try {
                System.out.print(message);

                int value = Integer.parseInt(scanner.nextLine());

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid integer!");
            }
        }
    }

    // ទទួលចំនួនទសភាគពីអ្នកប្រើ
    private double readDouble(String message) {

        while (true) {

            try {
                System.out.print(message);

                double value = Double.parseDouble(scanner.nextLine());

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
            }
        }
    }

    // ទទួលអត្ថបទពីអ្នកប្រើ
    private String readText(String message) {

        System.out.print(message);

        return scanner.nextLine().trim();
    }
}