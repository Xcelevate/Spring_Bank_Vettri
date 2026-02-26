package Victor_Bank.services;

import Victor_Bank.repository.CustomerRepository;
import Victor_Bank.Exception.InValidCredentialsException;
import Victor_Bank.Exception.InValidCustomerException;
import Victor_Bank.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class CustomerService {


    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository=customerRepository;
    }

    public boolean createCustomer(String name, String email, String password) {

        if (name == null || email == null || password == null ||
                name.isBlank() || email.isBlank() || password.isBlank()) {
            throw new InValidCredentialsException("Invalid input data");
        }

        Customer customer = new Customer(name, email, password);
        customerRepository.save(customer);

        return true;
    }

    public Customer getCustomerProfile(String name) {

        Optional<Customer> customer = customerRepository.findByName(name);

        if (customer.isEmpty()) {
            throw new InValidCustomerException("Customer not found");
        }

        return customer.get();
    }

    public void updateCustomerPassword(long id, String newPassword) {

        Customer customer = customerRepository.findById(id).orElse(null);

        if (customer == null) {
            throw new InValidCustomerException("Customer not found");
        }

        customer.setPassword(newPassword);

        customerRepository.save(customer);
    }

    public void deleteCustomer(long id) {

        Customer customer = customerRepository.findById(id).orElse(null);

        if (customer == null) {
            throw new InValidCustomerException("No customer to delete");
        }

        customerRepository.delete(customer);
    }
}
