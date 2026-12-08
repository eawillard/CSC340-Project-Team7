package LibraryPal.demo.service;

import LibraryPal.demo.entity.Book;
import LibraryPal.demo.entity.Customer;
import LibraryPal.demo.entity.Review;
import LibraryPal.demo.repository.BookRepository;
import LibraryPal.demo.repository.CustomerRepository;
import LibraryPal.demo.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    private static final int MAX_COMMENT_LENGTH = 255;

    private final ReviewRepository reviewRepository;
    private final CustomerRepository customerRepository;
    private final BookRepository bookRepository;

    public ReviewService(
            ReviewRepository reviewRepository,
            CustomerRepository customerRepository,
            BookRepository bookRepository) {
        this.reviewRepository = reviewRepository;
        this.customerRepository = customerRepository;
        this.bookRepository = bookRepository;
    }

    @Transactional
    public Review submit(Long customerId, Integer rating, String comment) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        Review review = new Review();
        review.setRating(rating);
        review.setComment(comment);
        review.setCustomer(customer);

        return reviewRepository.save(review);
    }

    @Transactional
    public Review update(
            Long reviewId,
            Long customerId,
            Integer rating,
            String comment) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Review not found"));

        if (!review.getCustomer().getId().equals(customerId)) {
            throw new IllegalArgumentException(
                    "You can only update your own reviews");
        }

        if (rating != null) {
            review.setRating(rating);
        }

        if (comment != null && !comment.isBlank()) {
            review.setComment(comment);
        }

        return reviewRepository.save(review);
    }

    // ---------- Customer book reviews (US-2) ----------

    // Write a review of a book. A customer has one review per book, so
    // writing again updates the existing review.
    @Transactional
    public Review reviewBook(
            Long customerId, Long bookId, String ratingText, String comment) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "That book could not be found"));

        int rating = parseRating(ratingText);

        String text = comment == null ? "" : comment.trim();
        if (text.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please write a few words about the book");
        }
        if (text.length() > MAX_COMMENT_LENGTH) {
            throw new IllegalArgumentException(
                    "Reviews can be at most " + MAX_COMMENT_LENGTH
                            + " characters");
        }

        Review review = reviewRepository
                .findByCustomerIdAndBookId(customerId, bookId)
                .orElseGet(Review::new);

        review.setCustomer(customer);
        review.setBook(book);
        review.setRating(rating);
        review.setComment(text);

        return reviewRepository.save(review);
    }

    @Transactional(readOnly = true)
    public List<Review> getForBook(Long bookId) {
        return reviewRepository.findByBookIdOrderByIdDesc(bookId);
    }

    @Transactional(readOnly = true)
    public List<Review> getForCustomer(Long customerId) {
        return reviewRepository.findByCustomerIdOrderByIdDesc(customerId);
    }

    @Transactional(readOnly = true)
    public Optional<Review> findCustomerReview(Long customerId, Long bookId) {
        return reviewRepository.findByCustomerIdAndBookId(customerId, bookId);
    }

    // Average rating as text such as "4.5", or null when there are none.
    public String averageRating(List<Review> reviews) {
        if (reviews == null || reviews.isEmpty()) {
            return null;
        }

        double average = reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0);

        return String.format(java.util.Locale.US, "%.1f", average);
    }

    // Customers can delete only their own reviews.
    @Transactional
    public void deleteOwn(Long customerId, Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "That review could not be found"));

        if (!review.getCustomer().getId().equals(customerId)) {
            throw new IllegalArgumentException(
                    "You can only delete your own reviews");
        }

        reviewRepository.delete(review);
    }

    private int parseRating(String text) {
        try {
            int rating = Integer.parseInt(text == null ? "" : text.trim());
            if (rating < 1 || rating > 5) {
                throw new NumberFormatException();
            }
            return rating;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Please choose a rating from 1 to 5 stars");
        }
    }
        // Providers can delete reviews.
        @Transactional
        public void deleteAsProvider(Long coordinatorId, Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
            .orElseThrow(() -> new IllegalArgumentException(
                "That review could not be found"));

        if (!isManagedByCoordinator(review.getBook(), coordinatorId)) {
            throw new IllegalArgumentException(
                "You can only delete reviews on your library's books");
        }

        reviewRepository.delete(review);
        }

        private boolean isManagedByCoordinator(Book book, Long coordinatorId) {
        return book != null
            && book.getLocalLibrary() != null
            && book.getLocalLibrary().getCoordinators() != null
            && book.getLocalLibrary().getCoordinators().stream()
                .anyMatch(coordinator ->
                    coordinator.getId().equals(coordinatorId));
        }
}
