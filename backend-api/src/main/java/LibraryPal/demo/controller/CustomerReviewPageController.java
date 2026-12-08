package LibraryPal.demo.controller;

import LibraryPal.demo.entity.Customer;
import LibraryPal.demo.service.ReviewService;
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

// write, change and delete book reviews (customer, US-2)
@Controller
@RequestMapping("/customer")
public class CustomerReviewPageController {

    private final CustomerSession customerSession;
    private final ReviewService reviewService;

    public CustomerReviewPageController(
            CustomerSession customerSession,
            ReviewService reviewService) {
        this.customerSession = customerSession;
        this.reviewService = reviewService;
    }

    @GetMapping("/reviews")
    public String myReviews(HttpSession session, Model model) {
        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        model.addAttribute("customer", customer);
        model.addAttribute("reviews",
                reviewService.getForCustomer(customer.getId()));
        return "customer/my-reviews";
    }

    // saves a new review, or updates the customer's review of this book.
    @PostMapping("/books/{bookId}/reviews")
    public String reviewBook(
            @PathVariable Long bookId,
            @RequestParam(defaultValue = "") String rating,
            @RequestParam(defaultValue = "") String comment,
            HttpSession session,
            RedirectAttributes redirect) {

        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        try {
            reviewService.reviewBook(
                    customer.getId(), bookId, rating, comment);
            redirect.addFlashAttribute("successMessage",
                    "Your review was saved.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/customer/books/" + bookId;
    }

    @PostMapping("/reviews/{id}/delete")
    public String deleteReview(
            @PathVariable Long id,
            HttpSession session,
            RedirectAttributes redirect) {

        Customer customer = customerSession.current(session);
        if (customer == null) {
            return CustomerSession.LOGIN;
        }

        try {
            reviewService.deleteOwn(customer.getId(), id);
            redirect.addFlashAttribute("successMessage",
                    "Your review was deleted.");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/customer/reviews";
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public String badId() {
        return "redirect:/customer/reviews";
    }
}
