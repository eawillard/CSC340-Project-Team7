package LibraryPal.demo.service;

import LibraryPal.demo.entity.Book;
import LibraryPal.demo.entity.LocalLibrary;
import LibraryPal.demo.repository.BookRepository;
import LibraryPal.demo.repository.LocalLibraryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

// Read-only library lookups for customers searching for a library.
@Service
public class LibraryBrowseService {

    private final LocalLibraryRepository libraryRepository;
    private final BookRepository bookRepository;

    public LibraryBrowseService(
            LocalLibraryRepository libraryRepository,
            BookRepository bookRepository) {
        this.libraryRepository = libraryRepository;
        this.bookRepository = bookRepository;
    }

    // All libraries, or those whose name or address contains the text.
    @Transactional(readOnly = true)
    public List<LocalLibrary> search(String query) {
        List<LocalLibrary> all = libraryRepository.findAll();

        if (query == null || query.isBlank()) {
            return all;
        }

        String text = query.trim().toLowerCase(Locale.ROOT);
        return all.stream()
                .filter(l -> contains(l.getName(), text)
                        || contains(l.getAddress(), text))
                .toList();
    }

    @Transactional(readOnly = true)
    public LocalLibrary getById(Long id) {
        return libraryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "That library could not be found"));
    }

    @Transactional(readOnly = true)
    public List<Book> getBooks(Long libraryId) {
        return bookRepository.findByLocalLibraryId(libraryId);
    }

    @Transactional(readOnly = true)
    public long countBooks(Long libraryId) {
        return bookRepository.countByLocalLibraryId(libraryId);
    }

    private boolean contains(String value, String text) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(text);
    }
}
