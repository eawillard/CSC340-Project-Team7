package LibraryPal.demo.controller;

import LibraryPal.demo.dto.MediaRequest;
import LibraryPal.demo.entity.Media;
import LibraryPal.demo.service.MediaService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/media")
public class MediaController {

    private final MediaService service;

    public MediaController(MediaService service) {
        this.service = service;
    }

    // Get logged-in coordinator ID
    private Long getCoordinatorId(HttpSession session) {

        Object id = session.getAttribute("coordinatorId");

        if (!(id instanceof Long coordinatorId)) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Please log in."
            );
        }

        return coordinatorId;
    }

    // Convert request into Media entity
    private Media toEntity(MediaRequest body) {

        Media media = new Media();

        media.setTitle(body.getTitle());
        media.setMediaType(body.getMediaType());
        media.setCreator(body.getCreator());
        media.setIsbn(body.getIsbn());
        media.setCategory(body.getCategory());
        media.setDescription(body.getDescription());
        media.setImageUrl(body.getImageUrl());
        media.setTotalCopies(body.getTotalCopies());
        media.setAvailableCopies(body.getAvailableCopies());
        media.setLocation(body.getLocation());

        return media;
    }

    // CREATE MEDIA
    @PostMapping
    public ResponseEntity<Media> create(
            @Valid @RequestBody MediaRequest body,
            HttpSession session) {

        Long coordinatorId = getCoordinatorId(session);

        Media created = service.create(
                toEntity(body),
                body.getLibraryId(),
                coordinatorId
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // GET ALL MEDIA
    @GetMapping
    public List<Media> getAll() {
        return service.getAll();
    }

    // GET MEDIA BY ID
    @GetMapping("/{id}")
    public Media getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // GET MEDIA BY LIBRARY
    @GetMapping("/library/{libraryId}")
    public List<Media> getByLibrary(
            @PathVariable Long libraryId) {

        return service.getByLibrary(libraryId);
    }

    // UPDATE MEDIA
    @PutMapping("/{id}")
    public Media update(
            @PathVariable Long id,
            @Valid @RequestBody MediaRequest body,
            HttpSession session) {

        Long coordinatorId = getCoordinatorId(session);

        return service.update(
                id,
                toEntity(body),
                body.getLibraryId(),
                coordinatorId
        );
    }

    // DELETE MEDIA
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id,
            HttpSession session) {

        Long coordinatorId = getCoordinatorId(session);

        service.delete(id, coordinatorId);

        return ResponseEntity.noContent().build();
    }
}
