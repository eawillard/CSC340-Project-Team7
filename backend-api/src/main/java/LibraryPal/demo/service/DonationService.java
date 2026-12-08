package LibraryPal.demo.service;

import LibraryPal.demo.entity.Customer;
import LibraryPal.demo.entity.Donation;
import LibraryPal.demo.entity.LocalLibrary;
import LibraryPal.demo.repository.CustomerRepository;
import LibraryPal.demo.repository.DonationRepository;
import LibraryPal.demo.repository.LocalLibraryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

// Customers offering books to a library (user story US-4).
@Service
public class DonationService {

    public static final List<String> CONDITIONS =
            List.of("New", "Like New", "Good", "Fair");

    private static final Set<String> VALID_CONDITIONS = Set.copyOf(CONDITIONS);
    private static final int MAX_TEXT = 255;
    private static final int MAX_NOTES = 1000;
    private static final String SUBMITTED_STATUS = "SUBMITTED";

    private final DonationRepository donationRepository;
    private final CustomerRepository customerRepository;
    private final LocalLibraryRepository libraryRepository;

    public DonationService(
            DonationRepository donationRepository,
            CustomerRepository customerRepository,
            LocalLibraryRepository libraryRepository) {
        this.donationRepository = donationRepository;
        this.customerRepository = customerRepository;
        this.libraryRepository = libraryRepository;
    }

    @Transactional
    public Donation submit(
            Long customerId, String libraryIdText, String title,
            String author, String isbn, String condition, String notes) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        LocalLibrary library = findLibrary(libraryIdText);

        String cleanTitle = require(title, "the book title");
        String cleanAuthor = require(author, "the author");
        String cleanNotes = notes == null ? "" : notes.trim();
        String cleanIsbn = isbn == null ? "" : isbn.trim();

        if (cleanTitle.length() > MAX_TEXT || cleanAuthor.length() > MAX_TEXT
                || cleanIsbn.length() > MAX_TEXT) {
            throw new IllegalArgumentException(
                    "Title, author and ISBN must be 255 characters or fewer");
        }
        if (cleanNotes.length() > MAX_NOTES) {
            throw new IllegalArgumentException(
                    "Notes must be 1000 characters or fewer");
        }
        if (condition == null || !VALID_CONDITIONS.contains(condition)) {
            throw new IllegalArgumentException(
                    "Please choose the condition of the book");
        }

        Donation donation = new Donation();
        donation.setCustomer(customer);
        donation.setLocalLibrary(library);
        donation.setTitle(cleanTitle);
        donation.setAuthor(cleanAuthor);
        donation.setIsbn(cleanIsbn.isEmpty() ? null : cleanIsbn);
        donation.setBookCondition(condition);
        donation.setNotes(cleanNotes.isEmpty() ? null : cleanNotes);
        donation.setStatus(SUBMITTED_STATUS);

        return donationRepository.save(donation);
    }

    @Transactional(readOnly = true)
    public List<Donation> getForCustomer(Long customerId) {
        return donationRepository
                .findByCustomerIdOrderByDateSubmittedDesc(customerId);
    }

    // One donation, only if it belongs to the customer.
    @Transactional(readOnly = true)
    public Donation getOwn(Long customerId, Long donationId) {
        Donation donation = donationRepository.findById(donationId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "That donation could not be found"));

        if (!donation.getCustomer().getId().equals(customerId)) {
            throw new IllegalArgumentException(
                    "That donation could not be found");
        }

        return donation;
    }

    private LocalLibrary findLibrary(String libraryIdText) {
        try {
            Long id = Long.valueOf(
                    libraryIdText == null ? "" : libraryIdText.trim());
            return libraryRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Please choose a library"));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please choose a library");
        }
    }

    private String require(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Please enter " + label);
        }
        return value.trim();
    }

    @Transactional(readOnly = true)
    public List<Donation> getForCoordinator(Long coordinatorId) {
    return donationRepository
        .findDistinctByLocalLibrary_Coordinators_IdOrderByDateSubmittedDesc(
            coordinatorId);
    }

    @Transactional(readOnly = true)
    public List<Donation> getPendingForCoordinator(Long coordinatorId) {
    return donationRepository
        .findDistinctByLocalLibrary_Coordinators_IdAndStatusOrderByDateSubmittedDesc(
            coordinatorId, SUBMITTED_STATUS);
    }
    @Transactional
public void updateDonationStatus(
        Long coordinatorId,
        Long donationId,
        String status) {

    if (!status.equals("ACCEPTED") && !status.equals("REJECTED")) {
        throw new IllegalArgumentException("Invalid donation status");
    }

    Donation donation = donationRepository.findById(donationId)
            .orElseThrow(() ->
                    new IllegalArgumentException("Donation not found"));

    boolean belongsToCoordinator = donation.getLocalLibrary()
            .getCoordinators()
            .stream()
            .anyMatch(c -> c.getId().equals(coordinatorId));

    if (!belongsToCoordinator) {
        throw new IllegalArgumentException("Donation not found");
    }

    if (!"SUBMITTED".equalsIgnoreCase(donation.getStatus())) {
        throw new IllegalArgumentException(
                "This donation has already been reviewed");
    }

    donation.setStatus(status);
    donationRepository.save(donation);
}
}
