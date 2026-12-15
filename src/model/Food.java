
package model; // កំណត់ថា Class នេះស្ថិតក្នុង Package model

public class Food { // បង្កើត Class Food សម្រាប់តំណាងឱ្យម្ហូបមួយមុខ

    private int foodId; // រក្សាទុកលេខសម្គាល់ម្ហូប
    private String name; // រក្សាទុកឈ្មោះម្ហូប
    private String category; // រក្សាទុកប្រភេទម្ហូប
    private double price; // រក្សាទុកតម្លៃម្ហូប
    private boolean available; // រក្សាទុកស្ថានភាពមានលក់ឬអត់

    public Food(int foodId, String name, String category, double price, boolean available) { // បង្កើត Constructor សម្រាប់កំណត់តម្លៃដំបូង
        this.foodId = foodId; // កំណត់លេខសម្គាល់ម្ហូប
        this.name = name; // កំណត់ឈ្មោះម្ហូប
        this.category = category; // កំណត់ប្រភេទម្ហូប
        this.price = price; // កំណត់តម្លៃម្ហូប
        this.available = available; // កំណត់ស្ថានភាពម្ហូប
    }

    public int getFoodId() { // បង្កើត Getter សម្រាប់យកលេខសម្គាល់
        return foodId; // ត្រឡប់លេខសម្គាល់ម្ហូប
    }

    public String getName() { // បង្កើត Getter សម្រាប់យកឈ្មោះ
        return name; // ត្រឡប់ឈ្មោះម្ហូប
    }

    public String getCategory() { // បង្កើត Getter សម្រាប់យកប្រភេទ
        return category; // ត្រឡប់ប្រភេទម្ហូប
    }

    public double getPrice() { // បង្កើត Getter សម្រាប់យកតម្លៃ
        return price; // ត្រឡប់តម្លៃម្ហូប
    }

    public boolean isAvailable() { // បង្កើត Getter សម្រាប់ពិនិត្យស្ថានភាព
        return available; // ត្រឡប់ស្ថានភាពមានលក់ឬអត់
    }

    public void setName(String name) { // បង្កើត Setter សម្រាប់កែឈ្មោះ
        this.name = name; // កំណត់ឈ្មោះថ្មី
    }

    public void setCategory(String category) { // បង្កើត Setter សម្រាប់កែប្រភេទ
        this.category = category; // កំណត់ប្រភេទថ្មី
    }

    public void setPrice(double price) { // បង្កើត Setter សម្រាប់កែតម្លៃ
        this.price = price; // កំណត់តម្លៃថ្មី
    }

    public void setAvailable(boolean available) { // បង្កើត Setter សម្រាប់កែស្ថានភាព
        this.available = available; // កំណត់ស្ថានភាពថ្មី
    }

    @Override // បញ្ជាក់ថាយើង Override Method ពី Object Class
    public String toString() { // បង្កើត Method សម្រាប់បង្ហាញព័ត៌មានម្ហូប
        return String.format( // រៀបចំទម្រង់អត្ថបទឱ្យមានរបៀប
                "ID: %d | Name: %s | Category: %s | Price: $%.2f | Available: %s", // កំណត់ទម្រង់បង្ហាញ
                foodId, name, category, price, available ? "Yes" : "No" // បញ្ចូលទិន្នន័យទៅក្នុងទម្រង់
        ); // បញ្ចប់ការបង្កើតអត្ថបទ
    } // បញ្ចប់ Method toString

} // បញ្ចប់ Class Food
