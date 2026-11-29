# OMS – Test Strategy

## 1. Objective

The objective is to validate the end-to-end Order Management System (OMS) workflow, covering user authentication, order creation, payment processing and order confirmation.

The strategy focuses on functional correctness, API validation, UI behaviour, data consistency, negative scenarios and automation reliability.

## 2. Scope of Testing

### In Scope

- User login with valid and invalid credentials.
- Order creation with valid product and quantity.
- Payment processing for successful and failed transactions.
- Order confirmation and status validation.
- API request and response validation.
- Database consistency validation using an H2 in-memory database.
- UI workflow validation using Selenium WebDriver.
- Negative scenarios and error handling.

### Out of Scope

- Real payment gateway integration.
- Production database integration.
- Performance and load testing.
- Real authentication provider integration.
- Cross-browser testing beyond the configured Chrome environment.

## 3. Test Scenarios

| ID | Scenario | Expected Result | Priority |
|---|---|---|---|
| TC01 | Login with valid credentials | User login successful | P0 |
| TC02 | Login with invalid credentials | Appropriate error displayed | P0 |
| TC03 | Create order with valid details | Order created successfully | P0 |
| TC04 | Create order with invalid details | Request rejected | P1 |
| TC05 | Process successful payment | Order status becomes CONFIRMED | P0 |
| TC06 | Process failed payment | Order status becomes PAYMENT_FAILED | P0 |
| TC07 | Retrieve order details | Correct order information returned | P0 |
| TC09 | Zero/negative quantity or empty product | 400 or UI validation error | P1 |
| TC10 | Invalid order token | 401 | P0 |
| TC11 | Unknown order retrieval or payment | 404 | P1 |
| TC12 | Invalid payment status | 400; order remains CREATED | P1 |
| TC08 | Validate order in database | Stored order details match expected values | P0 |

## 4. Test Automation Strategy

The framework uses Java 21, Selenium WebDriver, REST Assured, JUnit 5, Gradle, WireMock and H2.

### UI Automation
- Selenium WebDriver validates the user journey.
- Page Object Model separates page interactions from test logic.
- Reusable methods are maintained in page classes.
- Explicit waits are used to handle element synchronization.

### API Automation
- REST Assured validates API requests and responses.
- WireMock scenarios provide deterministic state transitions for exact order fixtures.
- Positive and negative scenarios are covered.
- HTTP status codes and response fields are validated.

### Database Validation
- H2 in-memory database simulates order persistence.
- The test simulates writes and retrieves records using JDBC with try-with-resources; this does not establish real backend persistence.
- Assertions validate order ID, product, quantity and status.

**Architecture assumption:** The static UI application and WireMock API tests are independent implementations. The UI currently uses local JavaScript, while API tests independently exercise mocked endpoints. H2 demonstrates database validation and is not connected to a real OMS backend.

## 5. Risk Assessment

| Risk | Impact | Mitigation |
|---|---|---|
| Invalid authentication | Unauthorized access | Validate authentication and negative login scenarios |
| Incorrect order details | Business and inventory issues | Validate product and quantity |
| Payment failure | Incorrect order confirmation | Verify payment and order status |
| Duplicate order submission | Duplicate transactions | Add idempotency validation in a real backend |
| Database inconsistency | Incorrect order records | Compare API and database values |
| UI synchronization issues | Flaky tests | Use explicit waits |
| External payment dependency | Unstable test execution | Use deterministic mock responses |

## 6. Test Pyramid

### Unit Tests
Validate individual business functions, input validation and utility methods. These are not currently implemented in this assessment.

### API Tests
Validate authentication, order creation, payment processing and order retrieval. These provide fast and reliable contract-level coverage.

### UI Tests
Validate critical user journeys through Selenium. UI tests are kept focused on high-priority workflows.

The strategy prioritizes more API and unit coverage, with fewer end-to-end UI tests.

## 7. Manual vs Automation Testing

### Suitable for Automation
- Repeated login scenarios.
- Order creation and retrieval.
- Payment success and failure.
- API response validation.
- Database consistency checks.
- Regression test execution.

### Suitable for Manual Testing
- Exploratory testing.
- Usability and visual validation.
- Accessibility checks.
- Real payment gateway behaviour.
- Business workflow clarification.
- Complex error and recovery scenarios.

## 8. Execution and Reporting

Execute the complete test suite using:

`./gradlew clean test`

On Windows:

`.\gradlew.bat clean test`

JUnit 5 reports the test execution results. Gradle test reports are generated under:

`build/reports/tests/test/index.html`

## 9. Future Improvements

- Integrate the UI with actual backend APIs.
- Add token expiry and authorization checks for retrieval and payment.
- Add duplicate order and idempotency scenarios.
- Add API schema validation.
- Add parallel execution and test data management.
- Verify the configured GitHub Actions workflow remotely.
- Add Allure reporting.
- Integrate with a real test database in an environment where one is available.

## 10. Conclusion

This strategy provides coverage of the critical OMS workflow through UI, API and simulated database validation. The framework is structured for maintainability and can be extended to integrate with real backend services and CI/CD pipelines.