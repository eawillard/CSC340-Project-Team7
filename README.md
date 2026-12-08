## Project Title
> LibraryPal

## Team Members
> Toni Graham

 

> Ashlyn Willard

 

## Description 
> LibraryPal is a platform that simplifies local libraries by helping users connect to the nearest one, allowing for more convenient ways to request books, schedule pick ups / drop offs, and take part in community efforts by donating books or leaving reviews. The system also supports providers who want to attract more readers and students to give them a more convenient experience.

## App Functions
1. Customer:
    1. Create/modify customer profile 
    2. Request and browse available books
    3. Schedule pick up / drop off
    4. Write reviews for book
    5. Search for local library
2. Provider:
    1. Create/modify/remove provider profile 
    2. Add/Remove books
    3. View customer statistics (requested books, view donations)  
    4. Connect user to local library

 ## Project Folder Structure

# LibraryPal

## Team Members
- Toni Graham
- Ashlyn Willard

## Description
LibraryPal is a web-based platform designed to connect customers with local libraries and make library services more convenient. Customers can create and manage accounts, browse available books, search for local libraries, schedule book pickups and drop-offs, cancel requests, and write book reviews. Library providers can manage their profiles and book inventory, as well as review and process customer service requests for their libraries.

The application stores and retrieves project information using a PostgreSQL database. It uses a Spring Boot backend and server-rendered FreeMarker pages to provide separate functionality for customers and library providers.

## App Functions

### 1. Customer
1. Create and manage a customer profile.
2. Browse and search available books.
3. View book information.
4. Schedule book pickup and drop-off requests.
5. View and cancel service requests.
6. Write and manage book reviews.
7. Search for and view local libraries.

### 2. Provider
1. Create, modify, and manage a provider profile.
2. Add and manage books in library inventory.
3. View customer service requests associated with assigned libraries.
4. Approve or deny pickup and drop-off requests.
5. View relevant library and customer activity information.

## Project Folder Structure

```text
CSC340-Project-Team7/
├── README.md
├── docs/
│   ├── SRS_document.md
│   ├── UML_Class_Diagram
│   └── [Project documentation and test plan]
│
└── backend-api/
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/
        │   │   └── LibraryPal/
        │   │       └── demo/
        │   │           ├── controller/
        │   │           ├── entity/
        │   │           ├── repository/
        │   │           └── service/
        │   │
        │   └── resources/
        │       ├── templates/
        │       ├── static/
        │       └── application.properties
        │
        └── test/
            └── java/
```


### Folder Organization

docs/ – Contains project documentation, including the Software Requirements Specification (SRS), UML class diagram, and test plan.

backend-api/ – Contains the Spring Boot application and Maven configuration.

controller/ – Handles incoming web requests, processes user actions, and connects the application's pages to the service layer.

entity/ – Contains the Java classes representing the application's data and database entities.

repository/ – Handles database access and queries using Spring Data JPA.

service/ – Contains the application's business logic, including book browsing, customer requests, reviews, and provider operations.

templates/ – Contains FreeMarker (.ftlh) files used to render the application's web pages.

static/ – Stores frontend resources such as CSS, JavaScript, and images.

test/ – Contains automated tests for the backend application.



### Applications Used:

Java

Spring Boot

Spring Data JPA

PostgreSQL

FreeMarker

HTML

CSS

JavaScript

Maven
