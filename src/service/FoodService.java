
package service; // កំណត់ Package សម្រាប់ Service

import model.Food; // នាំចូល Food Class
import functional.FoodCondition; // នាំចូល Custom Functional Interface

import java.util.*;
import java.util.function.Consumer; // នាំចូល Consumer
import java.util.function.Function; // នាំចូល Function
import java.util.function.Predicate; // នាំចូល Predicate
import java.util.stream.Collectors; // នាំចូល Collectors

public class FoodService { // បង្កើត FoodService Class

    private final List<Food> foods = new ArrayList<>(); // បង្កើត List សម្រាប់រក្សាទុក Food

    public FoodService() { // បង្កើត Constructor

        foods.add(new Food(1, "Fried Rice", "Main Course", 3.50, true)); // បន្ថែម Fried Rice
        foods.add(new Food(2, "Pizza", "Fast Food", 12.00, true)); // បន្ថែម Pizza
        foods.add(new Food(3, "Burger", "Fast Food", 8.50, true)); // បន្ថែម Burger
        foods.add(new Food(4, "Chicken Soup", "Soup", 5.00, false)); // បន្ថែម Chicken Soup
        foods.add(new Food(5, "Beef Steak", "Main Course", 18.00, true)); // បន្ថែម Beef Steak
        foods.add(new Food(6, "Orange Juice", "Drink", 2.50, true)); // បន្ថែម Orange Juice

    } // បញ្ចប់ Constructor

    public void addFood(Food food) { // បង្កើត Method សម្រាប់បន្ថែម Food

        boolean exists = foods.stream() // បង្កើត Stream ពី List
                .anyMatch(f -> f.getFoodId() == food.getFoodId()); // ពិនិត្យថា ID មានរួចហើយឬអត់

        if (exists) { // ពិនិត្យថា ID ស្ទួនឬអត់
            System.out.println("Food ID already exists!"); // បង្ហាញសារកំហុស
            return; // បញ្ឈប់ Method
        }

        foods.add(food); // បន្ថែម Food ទៅក្នុង List
        System.out.println("Food added successfully!"); // បង្ហាញសារជោគជ័យ

    } // បញ្ចប់ Method addFood

    public void displayAllFoods() { // បង្កើត Method សម្រាប់បង្ហាញ Food ទាំងអស់

        if (foods.isEmpty()) { // ពិនិត្យថា List ទទេឬអត់
            System.out.println("No foods found!"); // បង្ហាញសារថាគ្មាន Food
            return; // បញ្ឈប់ Method
        }

        foods.forEach(System.out::println); // បង្ហាញ Food នីមួយៗដោយប្រើ Method Reference

    } // បញ្ចប់ Method displayAllFoods

    public Optional<Food> findById(int id) { // បង្កើត Method ស្វែងរក Food តាម ID

        return foods.stream() // បង្កើត Stream ពី List
                .filter(food -> food.getFoodId() == id) // ជ្រើសរើស Food ដែលមាន ID ត្រូវគ្នា
                .findFirst(); // យក Food ដំបូងដែលត្រូវនឹងលក្ខខណ្ឌ

    } // បញ្ចប់ Method findById

    public List<Food> searchByName(String keyword) { // បង្កើត Method ស្វែងរក Food តាមឈ្មោះ

        return foods.stream() // បង្កើត Stream ពី List
                .filter(food -> food.getName().toLowerCase().contains(keyword.toLowerCase())) // ស្វែងរកឈ្មោះដែលមាន Keyword
                .collect(Collectors.toList()); // ប្រមូលលទ្ធផលទៅជា List

    } // បញ្ចប់ Method searchByName

    public List<Food> filterFoods(Predicate<Food> condition) { // បង្កើត Method Filter ដោយប្រើ Predicate

        return foods.stream() // បង្កើត Stream ពី List
                .filter(condition) // អនុវត្តលក្ខខណ្ឌដែលទទួលបាន
                .collect(Collectors.toList()); // ប្រមូលលទ្ធផលទៅជា List

    } // បញ្ចប់ Method filterFoods

    public List<Food> filterCustom(FoodCondition condition) { // បង្កើត Method Filter ដោយប្រើ Custom Interface

        return foods.stream() // បង្កើត Stream ពី List
                .filter(condition::test) // ហៅ Method test ដើម្បីពិនិត្យ Food
                .collect(Collectors.toList()); // ប្រមូលលទ្ធផលទៅជា List

    } // បញ្ចប់ Method filterCustom

    public void processFoods(Consumer<Food> action) { // បង្កើត Method ទទួលយក Consumer

        foods.forEach(action); // អនុវត្ត Action លើ Food នីមួយៗ

    } // បញ្ចប់ Method processFoods

    public List<String> getFoodNames() { // បង្កើត Method សម្រាប់យកឈ្មោះ Food ទាំងអស់

        Function<Food, String> getName = Food::getName; // បង្កើត Function សម្រាប់បម្លែង Food ទៅជា String

        return foods.stream() // បង្កើត Stream ពី List
                .map(getName) // បម្លែង Food នីមួយៗទៅជាឈ្មោះ
                .collect(Collectors.toList()); // ប្រមូលឈ្មោះទៅជា List

    } // បញ្ចប់ Method getFoodNames

    public List<Food> getAvailableFoods() { // បង្កើត Method យក Food ដែល Available (true)

        return foods.stream() // បង្កើត Stream ពី List foods
                .filter(Food::isAvailable) // ត្រងយកតែ Food ដែល available == true
                .collect(Collectors.toList()); // ប្រមូលលទ្ធផលទៅជា List<Food>

    } // បញ្ចប់ Method getAvailableFoods

    public List<Food> sortByPrice() { // បង្កើត Method តម្រៀប Food តាម Price ពីតូចទៅធំ

        return foods.stream() // បង្កើត Stream ពី List foods
                .sorted(Comparator.comparingDouble(Food::getPrice)) // តម្រៀបតាមតម្លៃពីតូចទៅធំ
                .collect(Collectors.toList()); // ប្រមូលលទ្ធផលទៅជា List<Food>

    } // បញ្ចប់ Method sortByPrice

    public List<Food> sortByPriceDescending() { // បង្កើត Method តម្រៀប Food តាម Price ពីធំទៅតូច

        return foods.stream() // បង្កើត Stream ពី List foods
                .sorted(Comparator.comparingDouble(Food::getPrice).reversed()) // តម្រៀបតាមតម្លៃពីធំទៅតូច
                .collect(Collectors.toList()); // ប្រមូលលទ្ធផលទៅជា List<Food>

    } // បញ្ចប់ Method sortByPriceDescending
    public Map<Boolean, List<Food>> groupFoodsByAvailability() { // បង្កើត Method ចែកក្រុម Food តាមស្ថានភាព available (true/false)

        return foods.stream() // បង្កើត Stream ពី List foods
                .collect(Collectors.groupingBy(Food::isAvailable)); // ចែកក្រុម Food តាមតម្លៃ available (true = មានលក់, false = មិនមានលក់)

    } // បញ្ចប់ Method groupFoodsByAvailability

    public Map<Boolean, List<Food>> partitionAvailableFoods() { // បង្កើត Method បែងចែក Food ជាក្រុម true និង false តាមស្ថានភាពលក់បាន

        return foods.stream() // បង្កើត Stream ពី List foods
                .collect(Collectors.partitioningBy(Food::isAvailable)); // បែងចែក Food តាម isAvailable() (true = អាចលក់បាន, false = មិនអាចលក់បាន)

    } // បញ្ចប់ Method partitionAvailableFoods

    public Map<Boolean, Long> countFoodsByAvailability() { // បង្កើត Method រាប់ចំនួន Food តាមស្ថានភាព available (true/false)

        return foods.stream() // បង្កើត Stream ពី List foods
                .collect(Collectors.groupingBy( // ចែកក្រុម Food តាមស្ថានភាព available
                        Food::isAvailable, // Key៖ true (មានលក់) ឬ false (មិនមានលក់)
                        Collectors.counting() // Value៖ រាប់ចំនួន Food ក្នុងក្រុមនីមួយៗ ត្រឡប់ជា Long
                )); // បញ្ចប់ការប្រមូលលទ្ធផលទៅជា Map<Boolean, Long>

    } // បញ្ចប់ Method countFoodsByAvailability

    public Map<String, Double> getTotalPriceByCategory() { // បង្កើត Method គណនាតម្លៃ Food សរុបតាម Category នីមួយៗ

        return foods.stream() // បង្កើត Stream ពី List foods
                .collect(Collectors.groupingBy( // ចែកក្រុម Food តាម Category
                        Food::getCategory, // Key៖ ឈ្មោះ Category (ឧទាហរណ៍៖ Main Course, Fast Food)
                        Collectors.summingDouble(Food::getPrice) // Value៖ គណនាផលបូក Price នៃ Food ក្នុង Category នីមួយៗ
                )); // បញ្ចប់ការប្រមូលលទ្ធផលទៅជា Map<String, Double>

    } // បញ្ចប់ Method getTotalPriceByCategory

} // បញ្ចប់ Class FoodService
