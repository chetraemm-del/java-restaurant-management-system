
package functional; // កំណត់ Package សម្រាប់ Functional Interface

import model.Food; // នាំចូល Food Class

@FunctionalInterface // បញ្ជាក់ថា Interface នេះត្រូវមាន Abstract Method តែមួយ
public interface FoodCondition { // បង្កើត Custom Functional Interface

    boolean test(Food food); // កំណត់ Method សម្រាប់ពិនិត្យលក្ខខណ្ឌរបស់ Food

} // បញ្ចប់ Interface
