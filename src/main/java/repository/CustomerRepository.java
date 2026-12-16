
package repository;

import entity.Customer;
import java.util.List;

public interface CustomerRepository {

    void save(Customer customer);

    void update(Customer customer);

    void delete(String customerId);

    Customer findById(String customerId);

    List<Customer> findAll();

    List<Customer> searchCustomers(String keyword);
}
