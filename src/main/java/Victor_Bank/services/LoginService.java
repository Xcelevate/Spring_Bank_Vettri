package Victor_Bank.services;

import Victor_Bank.repository.CustomerRepository;
import Victor_Bank.Exception.InValidCredentialsException;
import Victor_Bank.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {


    private final CustomerRepository customerRepository;

    public LoginService(CustomerRepository customerRepository){
        this.customerRepository=customerRepository;
    }


    public boolean login(String name, String password) {

        Optional<Customer> customer = customerRepository.findByName(name);

        if (customer.isEmpty()) {
            throw new InValidCredentialsException("No user Found");
        }
        Customer customer1 = customer.get();

        if (!customer1.getPassword().equals(password)) {
            throw new InValidCredentialsException("Invalid Credentials");
        }

        return true;
    }
}
