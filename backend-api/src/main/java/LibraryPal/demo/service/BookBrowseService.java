package LibraryPal.demo.service;

import LibraryPal.demo.entity.Book;
import LibraryPal.demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Read-only book lookups used by the customer pages.
@Service
public class BookBrowseService {

    private final BookRepository bookRepository;

    public BookBrowseService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // All books, or only books whose title or author contains the text.
    public List<Book> search(String query) {
        if (query == null || query.isBlank()) {
            return bookRepository.findAll();
        }

        String text = query.trim();
        return bookRepository
                .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
                        text, text);
    }

    
public Book getById(Long id) {
    return bookRepository.findBookWithLibraryById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                    "That book could not be found"));
}


    // Same search, limited to one library when libraryId is not null.
    public List<Book> search(String query, Long libraryId) {
        List<Book> books = search(query);

        if (libraryId == null) {
            return books;
        }

        return books.stream()
                .filter(b -> b.getLocalLibrary() != null
                        && libraryId.equals(b.getLocalLibrary().getId()))
                .toList();
    }
}
