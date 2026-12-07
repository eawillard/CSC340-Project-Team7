package LibraryPal.demo.service;

import LibraryPal.demo.entity.Coordinator;
import LibraryPal.demo.entity.LocalLibrary;
import LibraryPal.demo.entity.Media;
import LibraryPal.demo.repository.CoordinatorRepository;
import LibraryPal.demo.repository.LocalLibraryRepository;
import LibraryPal.demo.repository.MediaRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MediaService {

    private final MediaRepository mediaRepository;
    private final LocalLibraryRepository libraryRepository;
    private final CoordinatorRepository coordinatorRepository;

    public MediaService(
            MediaRepository mediaRepository,
            LocalLibraryRepository libraryRepository,
            CoordinatorRepository coordinatorRepository) {

        this.mediaRepository = mediaRepository;
        this.libraryRepository = libraryRepository;
        this.coordinatorRepository = coordinatorRepository;
    }

    // CUSTOMER: Browse all media
    public List<Media> getAll() {
        return mediaRepository.findAll();
    }

    // CUSTOMER: Browse available media
    public List<Media> getAvailable() {
        return mediaRepository.findByAvailableCopiesGreaterThan(0);
    }

    // CUSTOMER: Browse media by library
    public List<Media> getByLibrary(Long libraryId) {

        if (!libraryRepository.existsById(libraryId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Library not found");
        }

        return mediaRepository.findByLocalLibraryId(libraryId);
    }

    public Media getById(Long id) {
        return mediaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Media not found"));
    }

    // COORDINATOR: Add media
    @Transactional
    public Media create(
            Media request,
            Long libraryId,
            Long coordinatorId) {

        LocalLibrary library = getLibrary(libraryId);

        checkCoordinatorAssignment(coordinatorId, library.getId());

        validateCopies(request);

        Media media = new Media();

        updateFields(media, request);

    media.setAvailable(media.getAvailableCopies() > 0);
    media.setLocalLibrary(library);
    media.setImageUrl(updated.getImageUrl());

        return mediaRepository.save(media);
    }

    // COORDINATOR: Edit media
    @Transactional
    public Media update(
            Long id,
            Media updated,
            Long libraryId,
            Long coordinatorId) {

        Media media = getById(id);

        // Check access to existing library
        checkCoordinatorAssignment(
                coordinatorId,
                media.getLocalLibrary().getId());

        LocalLibrary library = getLibrary(libraryId);

        // Check access to requested library
        checkCoordinatorAssignment(coordinatorId, library.getId());

        // Prevent moving media between libraries
        if (!media.getLocalLibrary().getId().equals(library.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "You cannot move media to another library");
        }

        validateCopies(updated);

        int checkedOut =
                media.getTotalCopies() - media.getAvailableCopies();

        if (updated.getTotalCopies() < checkedOut) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Total copies cannot be less than copies checked out");
        }

        // Recalculate available copies
        updated.setAvailableCopies(
                updated.getTotalCopies() - checkedOut);

        updateFields(media, updated);

        return mediaRepository.save(media);
    }

    // COORDINATOR: Delete media
    @Transactional
    public void delete(Long id, Long coordinatorId) {

        Media media = getById(id);

        checkCoordinatorAssignment(
                coordinatorId,
                media.getLocalLibrary().getId());

        mediaRepository.delete(media);
    }

    // Find library
    private LocalLibrary getLibrary(Long libraryId) {

        return libraryRepository.findById(libraryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Library not found"));
    }

    // Check coordinator permissions
    private void checkCoordinatorAssignment(
            Long coordinatorId,
            Long libraryId) {

        Coordinator coordinator = coordinatorRepository
                .findById(coordinatorId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Coordinator not found"));

        boolean assigned = coordinator.getLibraries()
                .stream()
                .anyMatch(library ->
                        library.getId().equals(libraryId));

        if (!assigned) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You are not assigned to this library");
        }
    }

    // Validate copy numbers
    private void validateCopies(Media media) {

        if (media.getTotalCopies() == null
                || media.getAvailableCopies() == null
                || media.getTotalCopies() < 1
                || media.getAvailableCopies() < 0
                || media.getAvailableCopies() >
                   media.getTotalCopies()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid media copy numbers");
        }
    }

    // Update media fields
    private void updateFields(Media media, Media updated) {

    media.setTitle(updated.getTitle().trim());
    media.setMediaType(updated.getMediaType().trim());
    media.setCreator(updated.getCreator());
    media.setIsbn(updated.getIsbn());
    media.setCategory(updated.getCategory());
    media.setDescription(updated.getDescription().trim());
    media.setTotalCopies(updated.getTotalCopies());
    media.setAvailableCopies(updated.getAvailableCopies());
    media.setAvailable(updated.getAvailableCopies() > 0);
    media.setLocation(updated.getLocation().trim());
    media.setImageUrl(updated.getImageUrl());
    }
}