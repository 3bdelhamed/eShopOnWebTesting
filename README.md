# E-Shop Automated Testing Framework

## Overview

This project is a comprehensive automated testing framework built to validate the functionality, reliability, and security of the **eShopOnWeb** application. It combines both **UI testing** and **API testing** in a single scalable architecture, demonstrating real-world QA engineering practices.

The framework is designed to simulate real user behavior, validate backend services, and ensure end-to-end system integrity.

---

## Key Features

* End-to-End UI Testing using Selenium WebDriver
* REST API Testing using RestAssured
* Page Object Model (POM) design pattern for maintainability
* Role-based testing (Admin vs Normal User)
* Authentication and authorization validation
* Test coverage for critical business flows (Auth, Catalog, Basket, Orders)
* Reusable and scalable test architecture
* Token-based API authentication with JWT validation
* Negative and edge case testing

---

## Tech Stack

* **Language:** Java
* **UI Automation:** Selenium WebDriver
* **API Testing:** RestAssured
* **Test Framework:** TestNG
* **Build Tool:** Maven (assumed)
* **Driver Management:** WebDriverManager

---

## Project Structure

```
eshoptests/
│
├── config/          # Configuration (URLs, credentials, timeouts)
├── pages/           # Page Object Model classes
├── api/
│   ├── client/      # API clients (Auth, Catalog)
│   ├── models/      # Request/Response models
│   └── utils/       # Helper utilities
│
├── tests/
│   ├── ui/          # UI test scenarios
│   └── api/         # API test scenarios
```

---

## Test Coverage

### 1. Authentication Testing

#### UI

* Login success and failure scenarios
* Registration success and validation errors
* Logout functionality
* Session validation via protected pages

#### API

* Valid and invalid authentication
* Token generation and validation
* Role-based token verification

Example:

* Admin token contains role claim
* User token does not contain admin privileges

---

### 2. Authorization & Role-Based Access

* Admin access to dashboard and management pages
* Normal user restrictions
* Anonymous user redirection

---

### 3. Catalog Testing

#### API

* Pagination validation
* Filtering by brand and type
* Fetch item by ID
* Invalid ID handling

#### UI

* Product listing validation
* Product details visibility
* Pagination navigation

---

### 4. Basket & Checkout Flow

* Add product to basket
* Update quantity
* Checkout navigation validation

---

### 5. Orders & Profile

* View order history
* Update user profile
* Access control validation

---

### 6. Health & Availability

* API health check endpoints
* Swagger availability
* Response time validation

---

## Framework Design

### Page Object Model (POM)

All UI interactions are abstracted into page classes such as:

* `HomePage`
* `LoginPage`
* `AdminPage`
* `BasketPage`
* `ManagePage`

This improves:

* Code reusability
* Maintainability
* Readability

---

### API Client Layer

Encapsulates all API interactions:

* `AuthApiClient`
* `CatalogApiClient`

This separation ensures:

* Clean test logic
* Reusable request handling
* Easy extension

---

### Base Test Classes

* `BaseUITest` → WebDriver setup and teardown
* `BaseApiTest` → API setup and authentication

---

## Configuration

All environment settings are centralized:

* Base URLs
* API endpoints
* Test credentials
* Timeouts

Example:

This allows easy switching between environments.

---

## Running Tests

### Prerequisites

* Java JDK 8+
* Maven
* Chrome browser

### Run UI Tests

```
mvn test -Dtest=*ui*
```

### Run API Tests

```
mvn test -Dtest=*api*
```

### Run All Tests

```
mvn test
```

---

## Key Highlights (Skills Demonstrated)

* Designing scalable test automation frameworks
* Combining UI and API testing in one architecture
* Implementing Page Object Model correctly
* Handling authentication flows (UI + API)
* Validating JWT tokens and role-based access
* Writing robust negative test scenarios
* Working with dynamic data (e.g., generated emails)
* Building reusable and maintainable test utilities

---

## Challenges Solved

* Handling dynamic authentication state using protected endpoints
* Implementing reliable logout with fallback strategies (UI + JS execution)
* Dealing with API responses wrapped in objects instead of arrays
* Managing role-based behavior across UI and API layers
* Ensuring stability with explicit waits and retry strategies

---

## Future Improvements

* CI/CD integration (GitHub Actions / Jenkins)
* Parallel test execution
* Reporting (Allure or Extent Reports)
* Dockerized test environment
* Cross-browser testing