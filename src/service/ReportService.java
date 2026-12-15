package service;

import model.Food;
import model.Order;
import model.OrderItem;
import model.OrderStatus;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ReportService {

    // ទទួល OrderService ដើម្បីយកទិន្នន័យ Order
    private final OrderService orderService;

    // Constructor Injection
    public ReportService(OrderService orderService) {
        this.orderService = orderService;
    }

    // គណនាចំណូលសរុបពី Order ដែលបានបញ្ចប់
    public double calculateTotalRevenue() {
        return orderService.getAllOrders().stream()
                // រាប់តែ Order ដែលបានបញ្ចប់
                .filter(order -> order.getStatus() == OrderStatus.COMPLETED)

                // ទាញយកតម្លៃសរុបរបស់ Order នីមួយៗ
                .mapToDouble(Order::calculateTotal)

                // បូកចំណូលទាំងអស់
                .sum();
    }

    // រាប់ចំនួន Order តាម Status នីមួយៗ
    public Map<OrderStatus, Long> countOrdersByStatus() {
        return orderService.getAllOrders().stream()
                .collect(Collectors.groupingBy(
                        Order::getStatus,
                        Collectors.counting()
                ));
    }

    // រក Food ដែលលក់បានច្រើនជាងគេ
    public Optional<Food> getBestSellingFood() {

        // បំបែក Order ទាំងអស់ទៅជា OrderItem
        return orderService.getAllOrders().stream()
                .flatMap(order -> order.getItems().stream())

                // Group តាម Food ID ហើយបូក Quantity
                .collect(Collectors.groupingBy(
                        item -> item.getFood().getFoodId(),
                        Collectors.summingInt(OrderItem::getQuantity)
                ))

                // រក Food ID ដែលមាន Quantity ខ្ពស់បំផុត
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())

                // បម្លែង Entry ទៅជា Food
                .map(entry -> orderService.getAllOrders().stream()
                        .flatMap(order -> order.getItems().stream())
                        .map(OrderItem::getFood)
                        .filter(food -> food.getFoodId() == entry.getKey())
                        .findFirst()
                        .orElse(null));
    }

    // គណនាចំនួន Food ដែលបានលក់តាម Category
    public Map<String, Integer> getSalesByCategory() {

        return orderService.getAllOrders().stream()
                // បំបែក Order ទាំងអស់ទៅជា OrderItem
                .flatMap(order -> order.getItems().stream())

                // Group តាម Category
                .collect(Collectors.groupingBy(
                        item -> item.getFood().getCategory(),

                        // បូក Quantity របស់ Food ក្នុង Category នីមួយៗ
                        Collectors.summingInt(OrderItem::getQuantity)
                ));
    }

    // រក Category ដែលមានការលក់ច្រើនជាងគេ
    public Optional<String> getPopularCategory() {

        return getSalesByCategory().entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    // គណនាចំណូលតាម Order នីមួយៗ
    public Map<Integer, Double> getRevenueByOrder() {

        return orderService.getAllOrders().stream()
                .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
                .collect(Collectors.toMap(
                        Order::getOrderId,
                        Order::calculateTotal
                ));
    }

    // បង្ហាញរបាយការណ៍ទូទៅ
    public void displaySalesReport() {

        System.out.println("\n========== SALES REPORT ==========");

        // បង្ហាញចំណូលសរុប
        System.out.printf(
                "Total Revenue: $%.2f%n",
                calculateTotalRevenue()
        );

        // បង្ហាញ Food លក់ដាច់ជាងគេ
        getBestSellingFood().ifPresentOrElse(
                food -> System.out.println(
                        "Best Selling Food: " + food.getName()
                ),
                () -> System.out.println("Best Selling Food: No data")
        );

        // បង្ហាញ Category ពេញនិយម
        getPopularCategory().ifPresentOrElse(
                category -> System.out.println(
                        "Popular Category: " + category
                ),
                () -> System.out.println("Popular Category: No data")
        );

        // បង្ហាញចំនួន Order តាម Status
        System.out.println("\nOrders By Status:");

        countOrdersByStatus().forEach((status, count) ->
                System.out.println(status + ": " + count)
        );

        // បង្ហាញចំនួនលក់តាម Category
        System.out.println("\nSales By Category:");

        getSalesByCategory().forEach((category, quantity) ->
                System.out.println(category + ": " + quantity + " items")
        );

        System.out.println("==================================\n");
    }
}