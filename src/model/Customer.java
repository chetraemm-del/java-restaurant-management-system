package model;

public class Customer {

    // ព័ត៌មានសម្គាល់អតិថិជន
    private int customerId;
    private String name;
    private String phone;
    private String email;

    // Constructor សម្រាប់បង្កើតអតិថិជនថ្មី
    public Customer(int customerId, String name, String phone, String email) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    // Getter សម្រាប់ទាញយក Customer ID
    public int getCustomerId() {
        return customerId;
    }

    // Getter និង Setter សម្រាប់ឈ្មោះ
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter និង Setter សម្រាប់លេខទូរស័ព្ទ
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Getter និង Setter សម្រាប់ Email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // បម្លែងព័ត៌មាន Customer ទៅជា String សម្រាប់បង្ហាញ
    @Override
    public String toString() {
        return String.format(
                "ID: %d | Name: %s | Phone: %s | Email: %s",
                customerId, name, phone, email
        );
    }
}