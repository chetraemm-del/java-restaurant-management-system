package app; // កំណត់ Package សម្រាប់ Main Class

import functional.FoodCondition; // នាំចូល Custom Functional Interface
import model.Food; // នាំចូល Food Class
import service.FoodService; // នាំចូល FoodService Class

import java.util.List; // នាំចូល List
import java.util.Optional; // នាំចូល Optional

public class Main { // បង្កើត Main Class សម្រាប់ Test

    public static void main(String[] args) { // ចំណុចចាប់ផ្តើមនៃ Program

        FoodService foodService = new FoodService(); // បង្កើត Object នៃ FoodService

        System.out.println("=== 1. Display All Foods ==="); // បង្ហាញចំណងជើង Test ទី 1
        foodService.displayAllFoods(); // បង្ហាញ Food ទាំងអស់ដែលមានស្រាប់

        System.out.println("\n=== 2. Add New Food & Duplicate ID Test ==="); // បង្ហាញចំណងជើង Test ទី 2
        foodService.addFood(new Food(7, "Iced Latte", "Drink", 3.00, true)); // បន្ថែម Food ថ្មី (ID 7)
        foodService.addFood(new Food(2, "Duplicate Pizza", "Fast Food", 10.00, true)); // សាកបន្ថែម ID ស្ទួន (ID 2)

        System.out.println("\n=== 3. Find Food By ID ==="); // បង្ហាញចំណងជើង Test ទី 3
        Optional<Food> foundFood = foodService.findById(3); // ស្វែងរក Food ដែលមាន ID = 3
        foundFood.ifPresentOrElse( // ពិនិត្យលទ្ធផល Optional
                food -> System.out.println("Found: " + food), // បង្ហាញ Food បើរកឃើញ
                () -> System.out.println("Food with ID 3 not found.") // បង្ហាញសារបើរកមិនឃើញ
        );

        System.out.println("\n=== 4. Search By Name ==="); // បង្ហាញចំណងជើង Test ទី 4
        List<Food> searchResults = foodService.searchByName("rice"); // ស្វែងរកឈ្មោះដែលមានពាក្យ "rice" (មិនប្រកាន់អក្សរធំ/តូច)
        searchResults.forEach(System.out::println); // បង្ហាញលទ្ធផលស្វែងរក

        System.out.println("\n=== 5. Filter Foods Using Predicate (Price < 10) ==="); // បង្ហាញចំណងជើង Test ទី 5
        List<Food> affordableFoods = foodService.filterFoods(food -> food.getPrice() < 10.0); // ត្រង Food ដែលតម្លៃក្រោម 10
        affordableFoods.forEach(System.out::println); // បង្ហាញ Food ដែលត្រងបាន

        System.out.println("\n=== 6. Filter Foods Using Custom FoodCondition (Available & Price >= 5) ==="); // បង្ហាញចំណងជើង Test ទី 6
        FoodCondition availableOverFive = food -> food.isAvailable() && food.getPrice() >= 5.0; // បង្កើត Lambda សម្រាប់ FoodCondition
        List<Food> customFiltered = foodService.filterCustom(availableOverFive); // ហៅ filterCustom
        customFiltered.forEach(System.out::println); // បង្ហាញលទ្ធផល

        System.out.println("\n=== 7. Process Foods Using Consumer ==="); // បង្ហាញចំណងជើង Test ទី 7
        foodService.processFoods(food -> { // អនុវត្ត Action លើ Food នីមួយៗ
            String status = food.isAvailable() ? "Available" : "Out of Stock"; // កំណត់ស្ថានភាព
            System.out.println("- " + food.getName() + " ($" + food.getPrice() + ") -> " + status); // បង្ហាញព័ត៌មាន
        });

        System.out.println("\n=== 8. Get All Food Names Using Function ==="); // បង្ហាញចំណងជើង Test ទី 8
        List<String> foodNames = foodService.getFoodNames(); // យកបញ្ជីឈ្មោះ Food ទាំងអស់
        System.out.println(foodNames); // បង្ហាញ List នៃឈ្មោះ Food

    } // បញ្ចប់ main Method

} // បញ្ចប់ Main Class