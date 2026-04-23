# eShopOnWeb Test Automation Framework

An end-to-end (E2E) and API test automation framework designed for a modern e-commerce application (eShopOnWeb). This project demonstrates a scalable, maintainable, and robust approach to quality engineering by combining UI automation with API integration testing within a single unified repository.

## Project Overview

This framework was built to showcase advanced testing methodologies, featuring a clear separation of concerns, robust synchronization strategies, and reusable components. It validates critical business flows, including user authentication, catalog browsing, shopping cart management, and role-based access control (Admin vs. Normal User).

##  Technology Stack

* **Language:** Java 11+
* **UI Automation:** Selenium WebDriver
* **API Automation:** REST Assured
* **Test Runner:** TestNG
* **Driver Management:** WebDriverManager (Bonigarcia)
* **JSON Serialization/Deserialization:** Jackson (Jackson 2) & Lombok
* **Assertions:** TestNG Assertions & Hamcrest Matchers

##  Architecture & Design Patterns

This framework employs several industry-standard design patterns to ensure maintainability and reduce code duplication:

* **Page Object Model (POM):** UI elements and behaviors are encapsulated within dedicated Page classes (`HomePage`, `LoginPage`, `BasketPage`, etc.), completely separated from the test logic.
* **API Client Encapsulation:** REST Assured configurations and HTTP methods are abstracted into dedicated client classes (`AuthApiClient`, `CatalogApiClient`), making API tests highly readable and declarative.
* **Data Transfer Objects (DTOs) / POJOs:** Complex JSON payloads are mapped to strongly typed Java objects using Jackson, allowing for precise API payload manipulation and response validation.
* **Builder Pattern:** Utilized in API request payloads (e.g., `CreateCatalogItemRequest.Builder`) to cleanly construct complex JSON bodies.
* **Base Classes:** `BaseUITest`, `BaseApiTest`, and `BasePage` handle repetitive setup, teardown, and initialization logic (e.g., WebDriver lifecycle, implicit/explicit waits, and REST Assured base URI configurations).

## Key Features & Skills Showcased

* **Robust Synchronization:** Employs explicit waits (`WebDriverWait`) and custom expected conditions to handle dynamic web elements and prevent flaky UI tests.
* **Graceful Fallbacks:** Implements JavaScript Executor fallbacks for complex UI interactions (e.g., form submissions and robust logout handling in `HomePage.java`).
* **JWT Token Validation:** API tests do more than just check status codes; they decode JSON Web Tokens (JWT) to verify payload claims (e.g., verifying `Administrators` role claims).
* **Cross-Layer Testing:** Validates the application simultaneously from the UI (Selenium) and the backend (REST Assured), ensuring data integrity across layers.
* **Role-Based Access Control (RBAC) Testing:** Specific test suites validating proper routing and access denials for anonymous, standard, and administrative users.

## 📂 Project Structure

```text
eshoptests/
├── api/
│   ├── client/       # Abstracted REST Assured clients (Auth, Catalog)
│   ├── models/       # POJOs for serialization (Requests, Responses, DTOs)
│   └── utils/        # API utility helpers (Pretty printing, status checks)
├── config/           # Centralized test configuration (URLs, Credentials, Timeouts)
├── pages/            # Selenium Page Objects (POM)
└── tests/
    ├── api/          # Backend integration tests (Auth, Catalog, HealthChecks)
    └── ui/           # Frontend E2E tests (Admin, Basket, Checkout, Login)
```

## 🧪 Test Coverage

### UI Scenarios (`tests.ui.*`)
* **Authentication:** Registration, Login (Success/Failure), Logout mechanisms.
* **Shopping Flow:** Browsing the catalog, pagination, adding items to the basket, updating quantities, and proceeding to checkout.
* **User Profiles:** Updating phone numbers via the account management portal.
* **Security/RBAC:** Ensuring standard users cannot access the Admin dashboard, and verifying administrative privileges.

### API Scenarios (`tests.api.*`)
* **Health Checks:** Verifying the availability of `/health` and Swagger endpoints.
* **Authentication:** Validating credential handling, JWT generation, and token role claim accuracy.
* **Catalog Integration:** Fetching paginated catalog items, filtering by Brand/Type, and validating responses against missing or invalid data (400/404 handling).

## ▶️ Getting Started

### Prerequisites
* JDK 11 or higher installed.
* Maven or Gradle (depending on your build tool preference).
* Google Chrome (WebDriverManager will automatically fetch the corresponding driver).
* The target application (eShopOnWeb) running locally on `https://localhost:5002` (UI) and `https://localhost:5099` (API).

### Execution
*(Assuming Maven is used to manage dependencies and execution)*
To run the entire test suite:
```bash
mvn clean test
```
To run specific suites:
```bash
mvn test -Dtest=AuthApiTest,AdminTest
```

*** *Author Note: This framework is built to demonstrate modern test automation practices, prioritizing stability, clear reporting, and ease of maintenance.*