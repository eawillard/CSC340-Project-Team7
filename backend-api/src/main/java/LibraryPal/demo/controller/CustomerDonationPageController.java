package LibraryPal.demo.controller;

import LibraryPal.demo.entity.Customer;
import LibraryPal.demo.entity.Donation;
import LibraryPal.demo.service.DonationService;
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

// offer a book to donate to a library (customer US-4)
@Controller
@RequestMapping("/customer")
public class CustomerDonationPageController {

    private final CustomerSession customerSession;
    private final DonationService donationService;
    private final LibraryBrowseService libraryService;

    public CustomerDonationPageController(
            CustomerSession customerSession,
            DonationService donationService,
            LibraryBrowseService libraryService) {
        this.customerSession = customerSession;
        this.donationService = donationService;
        this.libraryService = libraryService;
    }

    @GetMapping("/donate")
    public String donateForm(HttpSession session, Model model) {
        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        fillForm(model, customer);
        return "customer/donate";
    }

    @PostMapping("/donate")
    public String donate(
            @RequestParam(defaultValue = "") String libraryId,
            @RequestParam(defaultValue = "") String title,
            @RequestParam(defaultValue = "") String author,
            @RequestParam(defaultValue = "") String isbn,
            @RequestParam(defaultValue = "") String condition,
            @RequestParam(defaultValue = "") String notes,
            HttpSession session,
            Model model) {

        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        try {
            Donation donation = donationService.submit(
                    customer.getId(), libraryId, title, author,
                    isbn, condition, notes);

            return "redirect:/customer/donations/" + donation.getId();
        } catch (IllegalArgumentException e) {
            fillForm(model, customer);
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("formLibraryId", libraryId);
            model.addAttribute("formTitle", title);
            model.addAttribute("formAuthor", author);
            model.addAttribute("formIsbn", isbn);
            model.addAttribute("formCondition", condition);
            model.addAttribute("formNotes", notes);
            return "customer/donate";
        }
    }

    // Confirmation page: the steps to follow to hand the book over
    @GetMapping("/donations/{id}")
    public String donationDetail(
            @PathVariable Long id,
            HttpSession session,
            Model model,
            RedirectAttributes redirect) {

        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        try {
            model.addAttribute("customer", customer);
            model.addAttribute("donation",
                    donationService.getOwn(customer.getId(), id));
            return "customer/donation-detail";
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/customer/donations";
        }
    }

    @GetMapping("/donations")
    public String myDonations(HttpSession session, Model model) {
        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        model.addAttribute("customer", customer);
        model.addAttribute("donations",
                donationService.getForCustomer(customer.getId()));
        return "customer/donations";
    }

    private void fillForm(Model model, Customer customer) {
        model.addAttribute("customer", customer);
        model.addAttribute("libraries", libraryService.search(null));
        model.addAttribute("conditions", DonationService.CONDITIONS);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public String badId() {
        return "redirect:/customer/donations";
    }
}
