package LibraryPal.demo.repository;

import LibraryPal.demo.entity.ServiceRequest;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRequestRepository
        extends JpaRepository<ServiceRequest, Long> {

    long countByStatusIgnoreCase(String status);

    @EntityGraph(attributePaths = {"book", "media", "customer"})
    List<ServiceRequest> findByCustomerIdOrderByScheduleDateAsc(
            Long customerId);

    // Existing book requests for providers
    @EntityGraph(attributePaths = {"book", "customer"})
    List<ServiceRequest>
    findByBook_LocalLibrary_IdInOrderByDateAddedDesc(
            List<Long> libraryIds);

    // New media requests for providers
    @EntityGraph(attributePaths = {"media", "customer"})
    List<ServiceRequest>
    findByMedia_LocalLibrary_IdInOrderByDateAddedDesc(
            List<Long> libraryIds);

    long countByBook_LocalLibrary_IdInAndStatusIgnoreCase(
            List<Long> libraryIds,
            String status);

    // New media request count
    long countByMedia_LocalLibrary_IdInAndStatusIgnoreCase(
            List<Long> libraryIds,
            String status);
}
