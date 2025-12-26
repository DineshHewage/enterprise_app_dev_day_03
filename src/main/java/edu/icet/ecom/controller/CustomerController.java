package edu.icet.ecom.controller;

import edu.icet.ecom.model.Customer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

@RestController
public class CustomerController {
    @GetMapping("/customer")
    List<Customer> getCustomers() {
        Customer customer = new Customer("Dinesh",35);
        return Arrays.asList(customer);
    }
}
