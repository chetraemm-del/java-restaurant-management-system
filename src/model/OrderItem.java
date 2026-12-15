package model;

public class OrderItem {

    // Food ដែលអតិថិជនបានបញ្ជាទិញ
    private Food food;

    // ចំនួន Food ដែលបានបញ្ជាទិញ
    private int quantity;

    // Constructor
    public OrderItem(Food food, int quantity) {
        this.food = food;
        this.quantity = quantity;
    }

    // Getter សម្រាប់ Food
    public Food getFood() {
        return food;
    }

    // Getter សម្រាប់ Quantity
    public int getQuantity() {
        return quantity;
    }

    // កំណត់ចំនួន Food ថ្មី
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // គណនាតម្លៃសរុបរបស់ Food ប្រភេទនេះ
    public double getSubtotal() {
        return food.getPrice() * quantity;
    }

    // បន្ថែមចំនួន Food
    public void increaseQuantity(int amount) {
        if (amount > 0) {
            quantity += amount;
        }
    }

    // បន្ថយចំនួន Food
    public void decreaseQuantity(int amount) {
        if (amount > 0 && quantity - amount >= 0) {
            quantity -= amount;
        }
    }

    // បង្ហាញព័ត៌មាន Order Item
    @Override
    public String toString() {
        return String.format(
                "%s | Quantity: %d | Subtotal: $%.2f",
                food.getName(), quantity, getSubtotal()
        );
    }
}