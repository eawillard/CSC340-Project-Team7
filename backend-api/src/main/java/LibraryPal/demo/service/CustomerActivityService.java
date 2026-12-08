package LibraryPal.demo.service;

import LibraryPal.demo.repository.DonationRepository;
import LibraryPal.demo.repository.ReviewRepository;
import LibraryPal.demo.repository.ServiceRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Counts shown on the customer dashboard and profile.
@Service
public class CustomerActivityService {

    // A plain class with getters so FreeMarker templates can read it.
    public static class Activity {
        private final long currentRequests;
        private final long completedPickups;
        private final long reviewsWritten;
        private final long donations;

        public Activity(
                long currentRequests,
                long completedPickups,
                long reviewsWritten,
                long donations) {
            this.currentRequests = currentRequests;
            this.completedPickups = completedPickups;
            this.reviewsWritten = reviewsWritten;
            this.donations = donations;
        }

        public long getCurrentRequests() { return currentRequests; }
        public long getCompletedPickups() { return completedPickups; }
        public long getReviewsWritten() { return reviewsWritten; }
        public long getDonations() { return donations; }
    }

    private final ServiceRequestRepository requestRepository;
    private final ReviewRepository reviewRepository;
    private final DonationRepository donationRepository;

    public CustomerActivityService(
            ServiceRequestRepository requestRepository,
            ReviewRepository reviewRepository,
            DonationRepository donationRepository) {
        this.requestRepository = requestRepository;
        this.reviewRepository = reviewRepository;
        this.donationRepository = donationRepository;
    }

    @Transactional(readOnly = true)
    public Activity forCustomer(Long customerId) {
        var requests = requestRepository
                .findByCustomerIdOrderByScheduleDateAsc(customerId);

        long current = requests.stream()
                .filter(r -> "PENDING".equalsIgnoreCase(r.getStatus())
                        || "APPROVED".equalsIgnoreCase(r.getStatus()))
                .count();

        long completed = requests.stream()
                .filter(r -> "COMPLETED".equalsIgnoreCase(r.getStatus())
                        && "PICKUP".equalsIgnoreCase(r.getRequestType()))
                .count();

        return new Activity(
                current,
                completed,
                reviewRepository.countByCustomerId(customerId),
                donationRepository.countByCustomerId(customerId));
    }
}
