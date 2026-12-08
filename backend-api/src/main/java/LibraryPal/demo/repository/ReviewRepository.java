package LibraryPal.demo.repository;

import LibraryPal.demo.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByCustomerId(Long customerId);

    List<Review> findByBookIdOrderByIdDesc(Long bookId);

    List<Review> findByCustomerIdOrderByIdDesc(Long customerId);

    Optional<Review> findByCustomerIdAndBookId(Long customerId, Long bookId);

    long countByCustomerId(Long customerId);
}
