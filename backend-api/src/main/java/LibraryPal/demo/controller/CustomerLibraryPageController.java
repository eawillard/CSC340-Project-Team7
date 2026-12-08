package LibraryPal.demo.controller;

import LibraryPal.demo.entity.Customer;
import LibraryPal.demo.entity.LocalLibrary;
import LibraryPal.demo.service.CustomerService;
import LibraryPal.demo.service.LibraryBrowseService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// search for a local library and connect to it (customer story)
@Controller
@RequestMapping("/customer/libraries")
public class CustomerLibraryPageController {

    private final CustomerSession customerSession;
    private final CustomerService customerService;
    private final LibraryBrowseService libraryService;

    public CustomerLibraryPageController(
            CustomerSession customerSession,
            CustomerService customerService,
            LibraryBrowseService libraryService) {
        this.customerSession = customerSession;
        this.customerService = customerService;
        this.libraryService = libraryService;
    }

    @GetMapping
    public String libraries(
            @RequestParam(required = false) String q,
            HttpSession session,
            Model model) {

        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        List<LocalLibrary> libraries = libraryService.search(q);

        // how many books each library has. FreeMarker looks maps up by text, so library id is used as a String key
        Map<String, Long> bookCounts = new LinkedHashMap<>();
        for (LocalLibrary library : libraries) {
            bookCounts.put(String.valueOf(library.getId()),
                    libraryService.countBooks(library.getId()));
        }

        model.addAttribute("customer", customer);
        model.addAttribute("libraries", libraries);
        model.addAttribute("bookCounts", bookCounts);
        model.addAttribute("q", q == null ? "" : q);
        return "customer/libraries";
    }

    @GetMapping("/{id}")
    public String libraryDetail(
            @PathVariable Long id,
            HttpSession session,
            Model model,
            RedirectAttributes redirect) {

        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        try {
            LocalLibrary library = libraryService.getById(id);

            boolean connected = customer.getLocalLibrary() != null
                    && customer.getLocalLibrary().getId().equals(id);

            model.addAttribute("customer", customer);
            model.addAttribute("library", library);
            model.addAttribute("books", libraryService.getBooks(id));
            model.addAttribute("connected", connected);
            return "customer/library-detail";
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/customer/libraries";
        }
    }

    @PostMapping("/{id}/connect")
    public String connect(
            @PathVariable Long id,
            HttpSession session,
            RedirectAttributes redirect) {

        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        try {
            customerService.connectLibrary(customer.getId(), id);
            redirect.addFlashAttribute("successMessage",
                    "You are now connected to this library.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/customer/libraries/" + id;
    }

    @PostMapping("/disconnect")
    public String disconnect(
            HttpSession session,
            RedirectAttributes redirect) {

        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        customerService.connectLibrary(customer.getId(), null);
        redirect.addFlashAttribute("successMessage",
                "You are no longer connected to a library.");
        return "redirect:/customer/libraries";
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public String badId() {
        return "redirect:/customer/libraries";
    }
}
