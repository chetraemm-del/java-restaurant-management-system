package service;

import model.Customer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerService {

    // រក្សាទុក Customer ទាំងអស់ក្នុង ArrayList
    private final List<Customer> customers = new ArrayList<>();

    // Constructor សម្រាប់បញ្ចូលទិន្នន័យសាកល្បង
    public CustomerService() {
        customers.add(new Customer(1, "Dara", "012345678", "dara@gmail.com"));
        customers.add(new Customer(2, "Sokha", "098765432", "sokha@gmail.com"));
        customers.add(new Customer(3, "Vanna", "011223344", "vanna@gmail.com"));
    }

    // បន្ថែម Customer ថ្មី
    public boolean addCustomer(Customer customer) {

        // ពិនិត្យថា Customer ID មានរួចហើយឬនៅ
        boolean exists = customers.stream()
                .anyMatch(c -> c.getCustomerId() == customer.getCustomerId());

        if (exists) {
            return false;
        }

        customers.add(customer);
        return true;
    }

    // បង្ហាញ Customer ទាំងអស់
    public void displayAllCustomers() {

        if (customers.isEmpty()) {
            System.out.println("No customers found!");
            return;
        }

        customers.forEach(System.out::println);
    }

    // ស្វែងរក Customer តាម ID
    public Optional<Customer> findCustomerById(int id) {
        return customers.stream()
                .filter(customer -> customer.getCustomerId() == id)
                .findFirst();
    }

    // ស្វែងរក Customer តាមឈ្មោះ
    public List<Customer> searchCustomersByName(String keyword) {
        return customers.stream()
                .filter(customer ->
                        customer.getName().toLowerCase()
                                .contains(keyword.toLowerCase()))
                .toList();
    }

    // ស្វែងរក Customer តាមលេខទូរស័ព្ទ
    public Optional<Customer> findCustomerByPhone(String phone) {
        return customers.stream()
                .filter(customer -> customer.getPhone().equals(phone))
                .findFirst();
    }

    // កែប្រែព័ត៌មាន Customer
    public boolean updateCustomer(int id, String name, String phone, String email) {

        Optional<Customer> optionalCustomer = findCustomerById(id);

        // ពិនិត្យថាមាន Customer នេះឬអត់
        if (optionalCustomer.isEmpty()) {
            return false;
        }

        Customer customer = optionalCustomer.get();

        // កែប្រែព័ត៌មានតាមរយៈ Setter
        customer.setName(name);
        customer.setPhone(phone);
        customer.setEmail(email);

        return true;
    }

    // លុប Customer តាម ID
    public boolean deleteCustomer(int id) {

        return customers.removeIf(
                customer -> customer.getCustomerId() == id
        );
    }

    // ទាញយកបញ្ជី Customer ទាំងអស់
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }

    // រាប់ចំនួន Customer
    public long countCustomers() {
        return customers.stream().count();
    }
}