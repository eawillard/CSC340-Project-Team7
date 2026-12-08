package LibraryPal.demo.service;

import LibraryPal.demo.entity.Media;
import LibraryPal.demo.repository.MediaRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MediaBrowseService {

    private final MediaRepository mediaRepository;

    public MediaBrowseService(MediaRepository mediaRepository) {
        this.mediaRepository = mediaRepository;
    }

    @Transactional(readOnly = true)
    public List<Media> getAvailableMedia() {
        return mediaRepository
                .findDistinctByAvailableCopiesGreaterThan(0);
    }
    @Transactional(readOnly = true)
    public Media getById(Long id) {
    return mediaRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                    "Media item could not be found"));
}
}
