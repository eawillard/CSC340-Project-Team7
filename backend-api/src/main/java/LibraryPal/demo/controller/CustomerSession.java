package LibraryPal.demo.controller;

import LibraryPal.demo.entity.Customer;
import LibraryPal.demo.service.CustomerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

// looks up the customer from the HTTP session, so every customer
// page controller finds the user the same way
@Component
public class CustomerSession {

    public static final String KEY = "customerId";
    public static final String LOGIN = "redirect:/customer/login";

    private final CustomerService customerService;

    public CustomerSession(CustomerService customerService) {
        this.customerService = customerService;
    }

    // The logged-in customer, or null when nobody is logged in.
    public Customer current(HttpSession session) {
        Object id = session.getAttribute(KEY);
        if (!(id instanceof Long customerId)) {
            return null;
        }

        try {
            return customerService.findById(customerId);
        } catch (IllegalArgumentException e) {
            session.invalidate();
            return null;
        }
    }
}
