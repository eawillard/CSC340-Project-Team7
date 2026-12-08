package LibraryPal.demo.service;

import LibraryPal.demo.entity.Customer;
import LibraryPal.demo.entity.LocalLibrary;
import LibraryPal.demo.repository.LocalLibraryRepository;
import LibraryPal.demo.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final LocalLibraryRepository libraryRepository;

    public CustomerService(
            CustomerRepository customerRepository,
            PasswordEncoder passwordEncoder,
            LocalLibraryRepository libraryRepository) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.libraryRepository = libraryRepository;
    }

    @Transactional
    public Customer register(Customer customer) {
        if (customerRepository.existsByUsername(customer.getUsername())) {
            throw new IllegalArgumentException("Username is already taken");
        }

        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        return customerRepository.save(customer);
    }

    @Transactional
    public Customer updateProfile(Long id, String name, String username) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));

        if (username != null && !username.equals(customer.getUsername())
                && customerRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username is already taken");
        }

        if (name != null && !name.isBlank()) {
            customer.setName(name);
        }

        if (username != null && !username.isBlank()) {
            customer.setUsername(username);
        }

        return customerRepository.save(customer);
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }

    // Check a username/password pair for login. The same message is used
    // for both failures so the page does not reveal which usernames exist.
    public Customer authenticate(String username, String password) {
        String name = username == null ? "" : username.trim();
        String rawPassword = password == null ? "" : password;

        Customer customer = customerRepository.findByUsername(name)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid username or password"));

        if (!passwordEncoder.matches(rawPassword, customer.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        return customer;
    }

    // Connect the customer to a library, or disconnect when libraryId is null.
    @Transactional
    public Customer connectLibrary(Long customerId, Long libraryId) {
        Customer customer = findById(customerId);

        if (libraryId == null) {
            customer.setLocalLibrary(null);
        } else {
            LocalLibrary library = libraryRepository.findById(libraryId)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "That library could not be found"));
            customer.setLocalLibrary(library);
        }

        return customerRepository.save(customer);
    }

    @Transactional
    public void changePassword(
            Long customerId,
            String currentPassword,
            String newPassword,
            String confirmPassword) {

        Customer customer = findById(customerId);

        if (currentPassword == null
                || !passwordEncoder.matches(
                        currentPassword, customer.getPassword())) {
            throw new IllegalArgumentException(
                    "Your current password is not correct");
        }

        if (newPassword == null || newPassword.length() < 6) {
            throw new IllegalArgumentException(
                    "The new password must be at least 6 characters");
        }

        if (!newPassword.equals(confirmPassword)) {
            throw new IllegalArgumentException(
                    "The new passwords do not match");
        }

        customer.setPassword(passwordEncoder.encode(newPassword));
        customerRepository.save(customer);
    }
}
