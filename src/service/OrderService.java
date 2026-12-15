package service;

import model.Customer;
import model.Food;
import model.Order;
import model.OrderItem;
import model.OrderStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderService {

    // រក្សាទុក Order ទាំងអស់
    private final List<Order> orders = new ArrayList<>();

    // ប្រើ Service ផ្សេងៗដើម្បីទទួលបានទិន្នន័យ
    private final FoodService foodService;
    private final CustomerService customerService;

    // ប្រើសម្រាប់បង្កើត Order ID ដោយស្វ័យប្រវត្តិ
    private int nextOrderId = 1;

    // Constructor ទទួល Dependency ពីខាងក្រៅ
    public OrderService(FoodService foodService, CustomerService customerService) {
        this.foodService = foodService;
        this.customerService = customerService;
    }

    // បង្កើត Order ថ្មីសម្រាប់ Customer
    public Optional<Order> createOrder(int customerId) {

        // ស្វែងរក Customer តាម ID
        Optional<Customer> customer = customerService.findCustomerById(customerId);

        // ប្រសិនបើរកមិនឃើញ មិនអាចបង្កើត Order បានទេ
        if (customer.isEmpty()) {
            return Optional.empty();
        }

        // បង្កើត Order ថ្មី
        Order order = new Order(nextOrderId++, customer.get());

        // រក្សាទុក Order ក្នុង List
        orders.add(order);

        return Optional.of(order);
    }

    // ស្វែងរក Order តាម ID
    public Optional<Order> findOrderById(int orderId) {
        return orders.stream()
                .filter(order -> order.getOrderId() == orderId)
                .findFirst();
    }

    // បន្ថែម Food ទៅក្នុង Order
    public boolean addFoodToOrder(int orderId, int foodId, int quantity) {

        // ពិនិត្យ Quantity
        if (quantity <= 0) {
            return false;
        }

        // ស្វែងរក Order
        Optional<Order> optionalOrder = findOrderById(orderId);

        // ស្វែងរក Food
        Optional<Food> optionalFood = foodService.findById(foodId);

        // ពិនិត្យថា Order និង Food មានឬអត់
        if (optionalOrder.isEmpty() || optionalFood.isEmpty()) {
            return false;
        }

        Order order = optionalOrder.get();
        Food food = optionalFood.get();

        // ពិនិត្យថា Food អាចលក់បានឬអត់
        if (!food.isAvailable()) {
            return false;
        }

        // ពិនិត្យថា Food មានក្នុង Order រួចហើយឬនៅ
        Optional<OrderItem> existingItem = order.getItems().stream()
                .filter(item -> item.getFood().getFoodId() == foodId)
                .findFirst();

        if (existingItem.isPresent()) {

            // ប្រសិនបើមានរួច បន្ថែម Quantity
            existingItem.get().increaseQuantity(quantity);

        } else {

            // ប្រសិនបើមិនទាន់មាន បង្កើត OrderItem ថ្មី
            OrderItem item = new OrderItem(food, quantity);
            order.addItem(item);
        }

        return true;
    }

    // ដក Food ចេញពី Order
    public boolean removeFoodFromOrder(int orderId, int foodId) {

        Optional<Order> optionalOrder = findOrderById(orderId);

        if (optionalOrder.isEmpty()) {
            return false;
        }

        Order order = optionalOrder.get();

        // ពិនិត្យថា Food មានក្នុង Order ឬអត់
        boolean exists = order.getItems().stream()
                .anyMatch(item -> item.getFood().getFoodId() == foodId);

        if (!exists) {
            return false;
        }

        // ដក Food ចេញពី Order
        order.removeItem(foodId);

        return true;
    }

    // កំណត់ Discount សម្រាប់ Order
    public boolean applyDiscount(int orderId, double discountRate) {

        Optional<Order> optionalOrder = findOrderById(orderId);

        if (optionalOrder.isEmpty()) {
            return false;
        }

        // កំណត់ Discount ដោយប្រើ Setter របស់ Order
        optionalOrder.get().setDiscountRate(discountRate);

        return true;
    }

    // ផ្លាស់ប្តូរ Order Status
    public boolean updateOrderStatus(int orderId, OrderStatus status) {

        Optional<Order> optionalOrder = findOrderById(orderId);

        if (optionalOrder.isEmpty()) {
            return false;
        }

        optionalOrder.get().setStatus(status);

        return true;
    }

    // បង្ហាញ Order ទាំងអស់
    public void displayAllOrders() {

        if (orders.isEmpty()) {
            System.out.println("No orders found!");
            return;
        }

        orders.forEach(System.out::println);
    }

    // បង្ហាញ Order Items របស់ Order មួយ
    public void displayOrderDetails(int orderId) {

        Optional<Order> optionalOrder = findOrderById(orderId);

        if (optionalOrder.isEmpty()) {
            System.out.println("Order not found!");
            return;
        }

        Order order = optionalOrder.get();

        System.out.println("\n========== ORDER DETAILS ==========");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomer().getName());
        System.out.println("Status: " + order.getStatus());

        // បង្ហាញ Food នីមួយៗក្នុង Order
        order.getItems().forEach(System.out::println);

        System.out.println("-----------------------------------");
        System.out.printf("Subtotal: $%.2f%n", order.calculateSubtotal());
        System.out.printf("Discount: $%.2f%n", order.calculateDiscount());
        System.out.printf("Tax: $%.2f%n", order.calculateTax());
        System.out.printf("Total: $%.2f%n", order.calculateTotal());
        System.out.println("===================================\n");
    }

    // ទាញយក Order ទាំងអស់
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    // ទាញយក Order តាម Customer ID
    public List<Order> getOrdersByCustomer(int customerId) {

        return orders.stream()
                .filter(order -> order.getCustomer().getCustomerId() == customerId)
                .toList();
    }

    // រាប់ចំនួន Order ទាំងអស់
    public long countOrders() {
        return orders.stream().count();
    }
}