package LibraryPal.demo.repository;

import LibraryPal.demo.entity.Donation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DonationRepository extends JpaRepository<Donation, Long> {

    List<Donation> findByCustomerIdOrderByDateSubmittedDesc(Long customerId);

    long countByCustomerId(Long customerId);

    List<Donation>
    findDistinctByLocalLibrary_Coordinators_IdOrderByDateSubmittedDesc(
            Long coordinatorId);

    List<Donation>
    findDistinctByLocalLibrary_Coordinators_IdAndStatusOrderByDateSubmittedDesc(
            Long coordinatorId, String status);
}

