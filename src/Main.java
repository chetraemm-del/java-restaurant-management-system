
import model.Food; // នាំចូល Food Class
import functional.FoodCondition; // នាំចូល Functional Interface

public class Main { // បង្កើត Main Class

    public static void main(String[] args) { // បង្កើត Main Method

        FoodCondition cheapFood = food -> food.getPrice() < 5; // ពិនិត្យម្ហូបដែលមានតម្លៃក្រោម $5

        FoodCondition expensiveFood = food -> food.getPrice() > 10; // ពិនិត្យម្ហូបដែលមានតម្លៃលើស $10

        FoodCondition availableFood = food -> food.isAvailable(); // ពិនិត្យម្ហូបដែលមានលក់

        FoodCondition mainCourse = food -> food.getCategory().equalsIgnoreCase("Main Course"); // ពិនិត្យប្រភេទ Main Course

        FoodCondition premiumFood = food -> food.getPrice() >= 15; // ពិនិត្យម្ហូបដែលមានតម្លៃចាប់ពី $15 ឡើងទៅ

        Food friedRice = new Food(1, "Fried Rice", "Main Course", 3.50, false); // បង្កើត Object ម្ហូប

        System.out.println(cheapFood.test(friedRice)); // បង្ហាញលទ្ធផល cheap food

        System.out.println(expensiveFood.test(friedRice)); // បង្ហាញលទ្ធផល expensive food

        System.out.println(availableFood.test(friedRice)); // បង្ហាញលទ្ធផល available food

        System.out.println(mainCourse.test(friedRice)); // បង្ហាញលទ្ធផល main course

        System.out.println(premiumFood.test(friedRice)); // បង្ហាញលទ្ធផល premium food

    } // បញ្ចប់ Main Method

} // បញ្ចប់ Main Class
