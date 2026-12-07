package LibraryPal.demo.repository;

import LibraryPal.demo.entity.ServiceRequest;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRequestRepository
        extends JpaRepository<ServiceRequest, Long> {

    long countByStatusIgnoreCase(String status);

    List<ServiceRequest> findByCustomerIdOrderByScheduleDateAsc(
            Long customerId);
    // provider side of service requests
    // Load the book and customer before rendering provider requests.
    @EntityGraph(attributePaths = {"book", "customer"})
    List<ServiceRequest>
    findByBook_LocalLibrary_IdInOrderByDateAddedDesc(
            List<Long> libraryIds);

    long countByBook_LocalLibrary_IdInAndStatusIgnoreCase(
            List<Long> libraryIds,
            String status);
}
