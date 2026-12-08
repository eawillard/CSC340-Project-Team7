package LibraryPal.demo.service;

import LibraryPal.demo.entity.Book;
import LibraryPal.demo.entity.Media;
import LibraryPal.demo.entity.Customer;
import LibraryPal.demo.entity.ServiceRequest;

import LibraryPal.demo.repository.BookRepository;
import LibraryPal.demo.repository.MediaRepository;
import LibraryPal.demo.repository.CustomerRepository;
import LibraryPal.demo.repository.ServiceRequestRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Set;

// Customer pickup/drop-off requests and provider approvals.
@Service
@Transactional
public class PickupService {

    public static final String PICKUP = "PICKUP";
    public static final String DROP_OFF = "DROP_OFF";

    private static final Set<String> ACTIVE_STATUSES =
            Set.of("PENDING", "APPROVED");

    private final ServiceRequestRepository requestRepository;
    private final CustomerRepository customerRepository;
    private final BookRepository bookRepository;
    private final MediaRepository mediaRepository;

    public PickupService(
            ServiceRequestRepository requestRepository,
            CustomerRepository customerRepository,
            BookRepository bookRepository,
            MediaRepository mediaRepository) {

        this.requestRepository = requestRepository;
        this.customerRepository = customerRepository;
        this.bookRepository = bookRepository;
        this.mediaRepository = mediaRepository;
    }

    // CUSTOMER: Schedule a pickup or drop-off.
    // Inventory is deducted only after provider approval.
    public ServiceRequest schedule(
            Long customerId,
            Long bookId,
            String requestType,
            String scheduleDateText) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Customer not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "That book could not be found"));

        String type = requestType == null
                ? ""
                : requestType.trim().toUpperCase();

        if (!type.equals(PICKUP) && !type.equals(DROP_OFF)) {
            throw new IllegalArgumentException(
                    "Please choose pickup or drop-off");
        }

        LocalDate date = parseDate(scheduleDateText);

        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "The date cannot be in the past");
        }

        boolean alreadyRequested = requestRepository
                .findByCustomerIdOrderByScheduleDateAsc(customerId)
                .stream()
                .anyMatch(r ->
                        r.getBook() != null
                        && r.getBook().getId().equals(bookId)
                        && r.getRequestType() != null
                        && r.getRequestType().equalsIgnoreCase(type)
                        && r.getStatus() != null
                        && ACTIVE_STATUSES.contains(
                                r.getStatus().toUpperCase()));

        if (alreadyRequested) {
            throw new IllegalArgumentException(
                    "You already have an active request of this type "
                    + "for this book");
        }

        if (PICKUP.equals(type)
                && book.getAvailableCopies() <= 0) {

            throw new IllegalArgumentException(
                    "No copies of this book are available right now");
        }

        ServiceRequest request = new ServiceRequest();

        request.setCustomer(customer);
        request.setBook(book);
        request.setRequestType(type);
        request.setScheduleDate(date);
        request.setLocation(book.getLocalLibrary().getName());
        request.setStatus("PENDING");
        request.setDateAdded(LocalDate.now());

        return requestRepository.save(request);
    }
    // CUSTOMER: Schedule a media pickup request.
public ServiceRequest scheduleMedia(
        Long customerId,
        Long mediaId,
        String requestType,
        String scheduleDateText) {

    Customer customer = customerRepository.findById(customerId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "Customer not found"));

    Media media = mediaRepository.findById(mediaId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "That media item could not be found"));

    String type = requestType == null
            ? ""
            : requestType.trim().toUpperCase();

    if (!type.equals(PICKUP) && !type.equals(DROP_OFF)) {
        throw new IllegalArgumentException(
                "Please choose pickup or drop-off");
    }

    LocalDate date = parseDate(scheduleDateText);

    if (date.isBefore(LocalDate.now())) {
        throw new IllegalArgumentException(
                "The date cannot be in the past");
    }

    boolean alreadyRequested = requestRepository
            .findByCustomerIdOrderByScheduleDateAsc(customerId)
            .stream()
            .anyMatch(r ->
                    r.getMedia() != null
                    && r.getMedia().getId().equals(mediaId)
                    && r.getRequestType() != null
                    && r.getRequestType().equalsIgnoreCase(type)
                    && r.getStatus() != null
                    && ACTIVE_STATUSES.contains(
                            r.getStatus().toUpperCase()));

    if (alreadyRequested) {
        throw new IllegalArgumentException(
                "You already have an active request for this media");
    }

    if (PICKUP.equals(type)
            && media.getAvailableCopies() <= 0) {
        throw new IllegalArgumentException(
                "No copies of this media are available");
    }

    ServiceRequest request = new ServiceRequest();

    request.setCustomer(customer);
    request.setMedia(media);
    request.setRequestType(type);
    request.setScheduleDate(date);
    request.setLocation(media.getLocalLibrary().getName());
    request.setStatus("PENDING");
    request.setDateAdded(LocalDate.now());

    return requestRepository.save(request);
}

    // CUSTOMER: Retrieve customer requests.
    @Transactional(readOnly = true)
    public List<ServiceRequest> getForCustomer(Long customerId) {

        return requestRepository
                .findByCustomerIdOrderByScheduleDateAsc(customerId);
    }

    // CUSTOMER: Cancel a request.
    public void cancel(Long customerId, Long requestId) {

        ServiceRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "That request could not be found"));

        validateCustomerOwnership(request, customerId);
        validateCancellationStatus(request);

        restoreApprovedPickupCopy(request);

        request.setStatus("CANCELLED");

        requestRepository.save(request);
    }

    private void validateCustomerOwnership(
            ServiceRequest request,
            Long customerId) {

        if (request.getCustomer() == null
                || !request.getCustomer().getId().equals(customerId)) {

            throw new IllegalArgumentException(
                    "You can only cancel your own requests");
        }
    }

    private void validateCancellationStatus(
            ServiceRequest request) {

        if (!ACTIVE_STATUSES.contains(
                request.getStatus().toUpperCase())) {

            throw new IllegalArgumentException(
                    "This request can no longer be cancelled");
        }
    }

    // Restore inventory only if an approved pickup is cancelled.
    private void restoreApprovedPickupCopy(
            ServiceRequest request) {

        if (!"APPROVED".equalsIgnoreCase(request.getStatus())
                || !PICKUP.equalsIgnoreCase(
                        request.getRequestType())) {
            return;
        }

        Book book = request.getBook();

        if (book != null
                && book.getAvailableCopies() < book.getTotalCopies()) {

            book.setAvailableCopies(
                    book.getAvailableCopies() + 1);

            bookRepository.save(book);
        }
    }

    // Validate and parse requested date.
    private LocalDate parseDate(String text) {

        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(
                    "Please choose a date");
        }

        try {
            return LocalDate.parse(text.trim());

        } catch (DateTimeParseException e) {

            throw new IllegalArgumentException(
                    "That date is not valid");
        }
    }

    // PROVIDER: Retrieve requests belonging to assigned libraries.
  @Transactional(readOnly = true)
public List<ServiceRequest> getForLibraries(
        List<Long> libraryIds) {

    if (libraryIds == null || libraryIds.isEmpty()) {
        return List.of();
    }

    List<ServiceRequest> requests = new java.util.ArrayList<>();

    requests.addAll(requestRepository
            .findByBook_LocalLibrary_IdInOrderByDateAddedDesc(
                    libraryIds));

    requests.addAll(requestRepository
            .findByMedia_LocalLibrary_IdInOrderByDateAddedDesc(
                    libraryIds));

    return requests;
}
   
    // PROVIDER: Approve or deny a book or media request.
    @Transactional
    public ServiceRequest updateProviderDecision(
            Long requestId,
            List<Long> libraryIds,
            String decision) {

        String normalizedDecision = normalizeDecision(decision);

        ServiceRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Request not found"));

        validateLibraryAssignment(request, libraryIds);

        if (!"PENDING".equalsIgnoreCase(request.getStatus())) {
            throw new IllegalArgumentException(
                    "This request has already been processed");
        }

        // Deduct one copy when an approved request is a pickup.
        if ("APPROVED".equals(normalizedDecision)
                && PICKUP.equalsIgnoreCase(request.getRequestType())) {

            if (request.getBook() != null) {

                // BOOK REQUEST
                Book book = request.getBook();

                if (book.getAvailableCopies() <= 0) {
                    throw new IllegalArgumentException(
                            "No available copies remain for this book");
                }

                book.setAvailableCopies(
                        book.getAvailableCopies() - 1);

                bookRepository.save(book);

                System.out.println("BOOK INVENTORY UPDATED: "
                        + book.getTitle());

            } else if (request.getMedia() != null) {

                // MEDIA REQUEST
                Media media = request.getMedia();

                if (media.getAvailableCopies() <= 0) {
                    throw new IllegalArgumentException(
                            "No available copies remain for this media");
                }

                media.setAvailableCopies(
                        media.getAvailableCopies() - 1);

                media.setAvailable(
                        media.getAvailableCopies() > 0);

                mediaRepository.save(media);

                System.out.println("MEDIA INVENTORY UPDATED: "
                        + media.getTitle());

            } else {
                throw new IllegalArgumentException(
                        "This request has no associated book or media");
            }
        }

        // A denied pending request does not change inventory.
        request.setStatus(normalizedDecision);

        return requestRepository.save(request);
    }

    // Validate provider decision.
    private String normalizeDecision(String decision) {

        if (decision == null || decision.isBlank()) {
            throw new IllegalArgumentException(
                    "Decision cannot be empty");
        }

        String normalized = decision.trim().toUpperCase();

        if (!normalized.equals("APPROVED")
                && !normalized.equals("DENIED")) {

            throw new IllegalArgumentException(
                    "Invalid decision");
        }

        return normalized;
    }

    // Ensure provider manages the library associated with
    // either the book or the media item.
    private void validateLibraryAssignment(
            ServiceRequest request,
            List<Long> libraryIds) {

        Long requestLibraryId = null;

        if (request.getBook() != null
                && request.getBook().getLocalLibrary() != null) {

            requestLibraryId = request.getBook()
                    .getLocalLibrary().getId();

        } else if (request.getMedia() != null
                && request.getMedia().getLocalLibrary() != null) {

            requestLibraryId = request.getMedia()
                    .getLocalLibrary().getId();
        }

        if (libraryIds == null
                || requestLibraryId == null
                || !libraryIds.contains(requestLibraryId)) {

            throw new IllegalArgumentException(
                    "You are not authorized to manage this request");
        }
    }
}
