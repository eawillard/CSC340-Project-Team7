package LibraryPal.demo.repository;

import LibraryPal.demo.entity.Media;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import java.util.Optional;

import java.util.List;

public interface MediaRepository extends JpaRepository<Media, Long> {

    // Find all media, including their associated libraries.
    @Override
    @EntityGraph(attributePaths = "localLibrary")
    List<Media> findAll();

    // Find one media record, including its associated library.
    @EntityGraph(attributePaths = "localLibrary")
    Optional<Media> findWithLocalLibraryById(Long id);

    // Find all media with at least one available copy.
    @EntityGraph(attributePaths = "localLibrary")
    List<Media> findByAvailableCopiesGreaterThan(Integer copies);

    @EntityGraph(attributePaths = "localLibrary")
    List<Media> findByLocalLibraryId(Long libraryId);

    long countByLocalLibraryId(Long libraryId);

    // Customer: retrieve all media with at least one available copy.
    @EntityGraph(attributePaths = "localLibrary")
    List<Media> findDistinctByAvailableCopiesGreaterThan(Integer copies);
}

