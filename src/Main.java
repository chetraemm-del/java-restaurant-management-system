
package app;

import menu.RestaurantMenu;
import service.CustomerService;
import service.FoodService;
import service.OrderService;
import service.ReportService;

public class Main {

    public static void main(String[] args) {

        // 1. បង្កើត Service សម្រាប់ Food
        FoodService foodService = new FoodService();

        // 2. បង្កើត Service សម្រាប់ Customer
        CustomerService customerService = new CustomerService();

        // 3. បង្កើត OrderService
        // OrderService ត្រូវការប្រើ FoodService និង CustomerService
        OrderService orderService = new OrderService(
                foodService,
                customerService
        );

        // 4. បង្កើត ReportService
        // ReportService ត្រូវការប្រើ OrderService
        ReportService reportService = new ReportService(orderService);

        // 5. បង្កើត RestaurantMenu
        // បញ្ជូន Services ទាំងអស់ទៅកាន់ Menu
        RestaurantMenu menu = new RestaurantMenu(
                foodService,
                customerService,
                orderService,
                reportService
        );

        // 6. ចាប់ផ្ដើមកម្មវិធី
        menu.start();
    }
}
