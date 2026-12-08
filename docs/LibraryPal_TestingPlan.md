# LibraryPal — Requirements Test Plan

**Project Name:** LibraryPal  
**Version:** 1.0  
**Date:** 2026-12-08  
**Purpose:** Requirements test plan for the LibraryPal application.

## Actors

- **Provider P:** Library Coordinator
- **Customer C:** User seeking library services
- **Service S:** Library Service offered by a Provider

## Use Cases

### 1. Provider: US-2.1 — Register & Manage Profile, US-2.2 — Define Services

1. Provider P1 creates a provider profile and logs in for the first time.
2. P1 updates their profile by assigning themselves to a library.
3. P1 navigates to the book collection and adds a new book B1 to their assigned library with the required information.
4. P1 saves the book information and verifies that B1 appears in the available book collection for customers.
5. P1 logs out.

### 2. Provider: US-2.3 — Manage Books

1. Provider P1 logs in and navigates to the book collection section.
2. P1 selects an existing book B1 from the library collection.
3. P1 edits the book information, such as its title, author, or description.
4. P1 saves the changes and verifies that the updated information appears in the collection.
5. P1 selects another existing book B2 and deletes it from the collection.
6. P1 verifies that B2 no longer appears in the available book collection.
7. P1 logs out.

### 3. Customer: US-1 — Create & Manage Customer Profile

1. Customer C1 navigates to the LibraryPal registration page.
2. C1 creates a customer account using the required registration information.
3. C1 logs in using their newly created account.
4. C1 navigates to their customer profile.
5. C1 views and updates their profile information.
6. C1 saves the changes and verifies that the updated information appears on their profile.
7. C1 logs out.

### 4. Customer: US-1 — Browse Books & Search for Local Libraries

1. Customer C1 logs in and navigates to the book browsing page.
2. C1 views the available books and their information, including titles, authors, and associated libraries.
3. C1 searches for a specific book using the search functionality.
4. C1 applies the available library filter to view books associated with their selected library.
5. C1 selects a book B1 to view its details.
6. C1 navigates to the local library search functionality and searches for available libraries.
7. C1 verifies that the displayed books and library information match the selected search and filter criteria.
8. C1 logs out.

### 5. Customer: US-1 — Request Books & Schedule Pickups/Drop-offs

1. Customer C1 logs in and navigates to the available book collection.
2. C1 selects a book B1 and views its details and availability.
3. C1 submits a request for B1 through the book request functionality.
4. C1 verifies that the request was successfully submitted.
5. C1 navigates to the customer requests section and views the submitted request and its current status.
6. C1 selects the available pickup/drop-off scheduling option for the requested book.
7. C1 submits the scheduling information and verifies that the information is saved.
8. C1 logs out.

### 6. Customer: US-1 — Write & Manage Book Reviews

1. Customer C1 logs in and navigates to the book collection.
2. C1 selects a book B1 and views its details and existing reviews.
3. C1 navigates to the review section for B1.
4. C1 submits a review with a rating between 1 and 5 stars and optional written feedback.
5. C1 saves the review and verifies that it appears with the correct rating and feedback.
6. C1 updates their previously submitted review.
7. C1 verifies that the updated review information is displayed.
8. C1 logs out.

### 7. Provider: US-2.4 — Manage Requests

1. Provider P1 logs in and navigates to the customer requests section.
2. P1 views submitted customer book requests.
3. P1 selects a request and views the associated book and customer information.
4. P1 reviews the submitted request information and either accepts or denies it.
5. P1 verifies that the request status has been updated.
6. P1 logs out.

### 8. Provider: US-2.5 — View Customer Reviews

1. Provider P1 logs in and navigates to the reviews section.
2. P1 views customer ratings and reviews.
3. P1 selects a review and reads the customer's feedback for a book.
4. P1 can delete a user's review if necessary.
5. P1 logs out.

---

## CROSS-CUTTING TEST SCENARIOS (Non-Functional Requirements)

### Performance Requirements

**Scenario P1: Book collection page response time under 1.5 seconds**

- **Setup:** Server under typical load.
- **Steps:**
  1. Measure response time for the provider's book collection page with 5 active providers and 10+ available books.
  2. Repeat 10 times.
- **Expected Outcome:** 95% of requests complete within 1.5 seconds.

**Scenario P2: Book management and customer requests respond within 4 seconds**

- **Setup:** Server under typical load with multiple providers accessing LibraryPal.
- **Steps:**
  1. Measure the response time when a provider adds, edits, or deletes a book from the collection.
  2. Measure the response time when a provider views and updates a customer book request.
  3. Repeat each operation 10 times.
- **Expected Outcome:** At least 90% of book management and request operations receive a response within 4 seconds.

### Security & Privacy Requirements

**Scenario S1: Role-based access control for provider and customer features**

- **Setup:** A customer attempts to access provider-only features.
- **Steps:**
  1. Customer C1 logs in to LibraryPal.
  2. C1 attempts to access provider-only features, such as book management and customer requests.
  3. Observe the system's response.
- **Expected Outcome:**
  - Access to provider-only features is denied.
  - Customers cannot add, edit, or delete books.
  - No sensitive provider information is exposed.

**Scenario S2: Provider access to customer information is restricted**

- **Setup:** Provider P1 is logged in and customer C1 has submitted a book request.
- **Steps:**
  1. Provider P1 navigates to the customer requests section.
  2. P1 views the customer information associated with the submitted request.
  3. P1 attempts to access private customer account information unrelated to the request.
  4. Observe the system's response.
- **Expected Outcome:**
  - Provider P1 can access customer information necessary to manage book requests.
  - Unauthorized access to private customer information is denied.
  - Customer information remains private.

### Usability Requirements

**Scenario U1: Customer completes common library tasks successfully**

- **Setup:** A customer participates in hallway testing with a facilitator observing the process.
- **Steps:**
  1. Customer creates an account and logs in to LibraryPal.
  2. Customer navigates to the book collection and searches for a specific book.
  3. Customer searches for a local library and views its available books.
  4. Customer submits a book request and views its request status.
  5. Customer navigates to a book's review section and submits a rating and written review.
- **Expected Outcome:**
  - Customer successfully creates an account and navigates the website.
  - Customer can locate books and local libraries using the available search functionality.
  - Customer can submit and view a book request.
  - Customer can submit a book review.
  - All tasks can be completed without external assistance.

**Scenario U2: Provider completes library management tasks within 5 minutes**

- **Setup:** A provider participates in hallway testing with a facilitator observing the process.
- **Steps:**
  1. Provider creates a profile and assigns themselves to a library.
  2. Provider adds a book to the library collection.
  3. Provider navigates to customer requests and views a submitted request.
  4. Provider accepts or denies the request.
  5. Record the total time taken to complete the tasks.
- **Expected Outcome:**
  - Provider successfully creates a profile, adds a book, and manages a customer request.
  - All tasks are completed within 5 minutes without external assistance.

---

**Project Repository:** https://github.com/eawillard/CSC340-Project-Team7