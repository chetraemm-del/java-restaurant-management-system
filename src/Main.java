
import model.Food; // នាំចូល Class Food ពី Package model

public class Main { // បង្កើត Main Class

    public static void main(String[] args) { // បង្កើត Main Method សម្រាប់ចាប់ផ្ដើមកម្មវិធី

        Food food = new Food(1, "Fried Rice", "Main Course", 3.50, true); // បង្កើត Object ម្ហូបមួយ

        System.out.println(food); // បង្ហាញព័ត៌មានម្ហូបតាមរយៈ toString
    } // បញ្ចប់ Main Method

} // បញ្ចប់ Main Class
