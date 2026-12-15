package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

    // ព័ត៌មានសម្គាល់ Order
    private int orderId;

    // អតិថិជនដែលបានធ្វើ Order
    private Customer customer;

    // បញ្ជី Food ដែលអតិថិជនបានបញ្ជាទិញ
    private List<OrderItem> items;

    // ពេលវេលាដែលបានបង្កើត Order
    private LocalDateTime orderDate;

    // ស្ថានភាពរបស់ Order
    private OrderStatus status;

    // អត្រាពន្ធ 10%
    private static final double TAX_RATE = 0.10;

    // អត្រាបញ្ចុះតម្លៃ
    private double discountRate;

    // Constructor
    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.PENDING;
        this.discountRate = 0.0;
    }

    // Getter សម្រាប់ Order ID
    public int getOrderId() {
        return orderId;
    }

    // Getter សម្រាប់ Customer
    public Customer getCustomer() {
        return customer;
    }

    // Getter សម្រាប់បញ្ជី Order Items
    public List<OrderItem> getItems() {
        return items;
    }

    // Getter សម្រាប់កាលបរិច្ឆេទ
    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    // Getter និង Setter សម្រាប់ Status
    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    // Getter និង Setter សម្រាប់ Discount Rate
    public double getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(double discountRate) {
        if (discountRate >= 0 && discountRate <= 1) {
            this.discountRate = discountRate;
        }
    }

    // បន្ថែម Food ចូលក្នុង Order
    public void addItem(OrderItem item) {
        items.add(item);
    }

    // លុប Order Item តាម Food ID
    public void removeItem(int foodId) {
        items.removeIf(item ->
                item.getFood().getFoodId() == foodId
        );
    }

    // គណនាតម្លៃ Food ទាំងអស់មុនបញ្ចុះតម្លៃ និងពន្ធ
    public double calculateSubtotal() {
        return items.stream()
                .mapToDouble(OrderItem::getSubtotal)
                .sum();
    }

    // គណនាចំនួនប្រាក់ដែលត្រូវបញ្ចុះតម្លៃ
    public double calculateDiscount() {
        return calculateSubtotal() * discountRate;
    }

    // គណនាពន្ធ 10% បន្ទាប់ពីបញ្ចុះតម្លៃ
    public double calculateTax() {
        return (calculateSubtotal() - calculateDiscount()) * TAX_RATE;
    }

    // គណនាតម្លៃសរុបដែលអតិថិជនត្រូវបង់
    public double calculateTotal() {
        return calculateSubtotal()
                - calculateDiscount()
                + calculateTax();
    }

    // បង្ហាញព័ត៌មាន Order
    @Override
    public String toString() {
        return String.format(
                "Order ID: %d | Customer: %s | Status: %s | Total: $%.2f",
                orderId,
                customer.getName(),
                status,
                calculateTotal()
        );
    }
}