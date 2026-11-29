# FleetPanda OMS – End-to-End Automation Assessment

## Project Overview

This project demonstrates an automation framework for a simplified Order Management System (OMS).

The business workflow covers:

1. User Login
2. Create Order
3. Process Payment
4. Order Confirmation

The framework demonstrates:

- End-to-end UI workflow automation.
- API automation with positive and negative scenarios.
- Reusable Page Object Model and API client abstractions.
- Stateful API mocking using WireMock.
- Simulated database validation using H2.
- Configurable browser execution and demonstration mode.
- Automated test reporting.
- CI/CD integration using GitHub Actions.
- Risk-based test strategy and AI testing approach.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium WebDriver | UI automation |
| REST Assured | API automation |
| JUnit 5 | Test execution and assertions |
| Gradle | Build and dependency management |
| WireMock | Stateful mock API server |
| H2 Database | Simulated database validation |
| JDBC | Database connectivity and queries |
| Jackson | JSON serialization |
| GitHub Actions | CI/CD integration |
| Gradle HTML Reports | Test execution reporting |

## Project Structure

```text
oms-automation/
│
├── .github/
│   └── workflows/
│       └── automation.yml
│
├── src/
│   └── test/
│       ├── java/com/fleetpanda/automation/
│       │   ├── base/
│       │   │   └── BaseTest.java
│       │   │
│       │   ├── clients/
│       │   │   ├── AuthClient.java
│       │   │   ├── OrderClient.java
│       │   │   └── PaymentClient.java
│       │   │
│       │   ├── config/
│       │   │   ├── MockApiServer.java
│       │   │   ├── MockApiStubs.java
│       │   │   └── DatabaseManager.java
│       │   │
│       │   ├── pages/
│       │   │   ├── BasePage.java
│       │   │   ├── LoginPage.java
│       │   │   ├── OrderPage.java
│       │   │   ├── PaymentPage.java
│       │   │   └── ConfirmationPage.java
│       │   │
│       │   ├── tests/
│       │   │   ├── AuthApiTest.java
│       │   │   ├── OrderApiTest.java
│       │   │   └── OrderFlowTest.java
│       │   │
│       │   └── utils/
│       │       └── TestData.java
│       │
│       └── resources/
│           └── oms-ui/
│               └── index.html
│
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
│
├── .gitignore
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
├── TEST_STRATEGY.md
├── AI_TESTING_APPROACH.md
└── README.md
```

## Framework Design

The framework follows a modular and layered architecture to improve maintainability, readability and reusability.

| Component | Responsibility |
|---|---|
| BaseTest | Browser initialization, configuration and cleanup |
| BasePage | Reusable Selenium actions, explicit waits and scrolling |
| Page Objects | UI locators and business-specific page actions |
| API Clients | Reusable API requests and request payload construction |
| MockApiServer | WireMock server lifecycle management |
| MockApiStubs | Mock API responses and order state transitions |
| DatabaseManager | H2 database operations and resource management |
| TestData | Centralized reusable test data |
| Test Classes | Business scenarios and assertions |

The framework separates test logic from UI interactions, API communication and infrastructure configuration.

## Prerequisites

- Java 21
- Git
- Google Chrome browser
- IntelliJ IDEA (recommended)
- Internet connection for initial dependency and driver downloads

Selenium Manager automatically manages a compatible ChromeDriver in supported environments.

A separate Gradle installation is not required because the project includes the Gradle Wrapper.

No external API server, database installation or payment gateway is required.

## Setup Instructions

1. Clone the repository:

```bash
git clone https://github.com/JoydutBag/oms-automation.git
cd oms-automation
```

2. Open the project in IntelliJ IDEA.

3. Configure Java 21 as the project SDK.

4. Allow Gradle to synchronize and download dependencies.

5. Verify that Google Chrome is installed.

6. Execute the automation suite using the Gradle Wrapper.

## Execute Tests

### Run Complete Automation Suite

The complete suite includes UI, API and simulated database validation tests.

**Windows PowerShell:**

```powershell
.\gradlew.bat clean test
```

**Linux / macOS:**

```bash
./gradlew clean test
```

If execution permission is required on Linux or macOS:

```bash
chmod +x gradlew
```

### Run Authentication API Tests

**Windows:**

```powershell
.\gradlew.bat test --rerun-tasks --tests "*AuthApiTest"
```

**Linux / macOS:**

```bash
./gradlew test --rerun-tasks --tests "*AuthApiTest"
```

### Run Order, Payment and Database Tests

**Windows:**

```powershell
.\gradlew.bat test --rerun-tasks --tests "*OrderApiTest"
```

**Linux / macOS:**

```bash
./gradlew test --rerun-tasks --tests "*OrderApiTest"
```

### Run UI Tests

**Windows:**

```powershell
.\gradlew.bat test --rerun-tasks --tests "*OrderFlowTest"
```

**Linux / macOS:**

```bash
./gradlew test --rerun-tasks --tests "*OrderFlowTest"
```

By default, UI tests execute in headless browser mode.

## Browser Demonstration Mode

The framework supports configurable browser visibility, optional demonstration delays and automatic scrolling to relevant UI elements.

### Run UI Tests in Visible Browser Mode

**Windows:**

```powershell
.\gradlew.bat test --rerun-tasks --tests "*OrderFlowTest" -Pheadless=false
```

**Linux / macOS:**

```bash
./gradlew test --rerun-tasks --tests "*OrderFlowTest" -Pheadless=false
```

### Run End-to-End Browser Demonstration

This execution mode allows stakeholders to observe the complete successful OMS workflow with a configurable delay between business actions.

**Windows:**

```powershell
.\gradlew.bat test --rerun-tasks --tests "*OrderFlowTest.shouldCreateOrderAndCompletePayment" -Pheadless=false -PdemoDelay=3000
```

**Linux / macOS:**

```bash
./gradlew test --rerun-tasks --tests "*OrderFlowTest.shouldCreateOrderAndCompletePayment" -Pheadless=false -PdemoDelay=3000
```

### Configuration Properties

| Property | Default | Description |
|---|---|---|
| headless | true | Controls browser visibility |
| demoDelay | 0 | Optional demonstration delay in milliseconds |

The demonstration mode allows stakeholders to observe:

1. Application launch.
2. User login.
3. Order creation.
4. Payment processing.
5. Order confirmation.

Automatic scrolling keeps relevant UI elements visible during execution.

The demonstration delay is disabled by default and does not impact regular automation or CI/CD execution.

Selenium explicit waits are used for element synchronization. Demonstration delays are used only for visual presentation.

## Automation Coverage

The framework contains 18 automated test scenarios covering positive flows, negative flows, boundary conditions and simulated database validation.

### UI Tests (4)

| Test Scenario | Expected Result |
|---|---|
| Successful end-to-end order workflow | Order is created, payment succeeds and order is confirmed |
| Invalid login | Appropriate authentication error is displayed |
| Payment failure | Payment failure is displayed and order is not confirmed |
| Invalid order quantity | Order creation is rejected and payment section does not open |

### Authentication API Tests (2)

| Test Scenario | Expected Result |
|---|---|
| Successful authentication | HTTP 200 and authentication token returned |
| Invalid authentication | HTTP 401 Unauthorized |

### Order and Payment API Tests (11)

| Test Scenario | Expected Result |
|---|---|
| Successful order creation | Order is created with expected response details |
| Successful payment | Payment succeeds and order becomes CONFIRMED |
| Failed payment | Payment fails and order becomes PAYMENT_FAILED |
| Retrieve order details | Expected order details are returned |
| Zero order quantity | HTTP 400 Bad Request |
| Negative order quantity | HTTP 400 Bad Request |
| Empty product | HTTP 400 Bad Request |
| Invalid authentication token | HTTP 401 Unauthorized |
| Retrieve unknown order | HTTP 404 Not Found |
| Payment for unknown order | HTTP 404 Not Found |
| Invalid payment status | HTTP 400 Bad Request |

The API tests validate HTTP status codes, response fields and relevant business states.

### Database Validation Test (1)

The database validation scenario demonstrates data consistency between the mock API response and an H2 database record.

The following fields are validated:

- Order ID
- Product
- Quantity
- Order status

The database validation is implemented using H2 and JDBC.

## Mock API Design

WireMock is used to simulate OMS API endpoints without requiring an external backend application.

| HTTP Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/login | User authentication |
| POST | /api/orders | Create an order |
| GET | /api/orders/{orderId} | Retrieve order details |
| POST | /api/payments | Process payment |

The mock server supports positive and negative responses.

WireMock scenarios are used to simulate order state transitions.

### Successful Payment Flow

```text
Order Created
      |
      v
   CREATED
      |
      v
Payment Successful
      |
      v
  CONFIRMED
```

### Failed Payment Flow

```text
Order Created
      |
      v
   CREATED
      |
      v
 Payment Failed
      |
      v
 PAYMENT_FAILED
```

The order retrieval response reflects the configured mock scenario state.

The mock server uses a dynamically assigned port to reduce port conflicts.

Order API tests start with a fresh mock server to avoid dependencies between test scenarios.

## Database Validation Approach

H2 is used as an in-memory database to demonstrate how order data consistency can be validated.

The simulated validation workflow is:

1. Create an order using the mock API.
2. Extract order details from the API response.
3. Insert the simulated order record into the H2 database.
4. Retrieve the order using a JDBC query.
5. Compare database values with the expected order details.
6. Validate the simulated order status.

JDBC resources are managed using try-with-resources to ensure proper resource cleanup.

### Production Database Validation Approach

In a real OMS environment, the application backend would be responsible for persisting order and payment information.

The automation framework would:

1. Create an order through the application API.
2. Allow the backend to persist the order.
3. Query the test database independently using the order ID.
4. Compare database values with API response values.
5. Process payment through the application API.
6. Verify the updated order and payment states in the database.

The current H2 implementation is a simulation and does not verify independent backend persistence.

## Test Execution Results

The complete automation suite has been successfully executed and verified locally.

| Test Category | Total | Passed | Failed |
|---|---:|---:|---:|
| Authentication API | 2 | 2 | 0 |
| Order and Payment API | 11 | 11 | 0 |
| Database Validation | 1 | 1 | 0 |
| Selenium UI | 4 | 4 | 0 |
| **Total** | **18** | **18** | **0** |

### Latest Local Execution Summary

- Total tests: 18
- Passed: 18
- Failed: 0
- Skipped: 0
- Success rate: 100%
- Latest build duration: 24 seconds
- Build status: SUCCESSFUL
- Visible browser execution: Verified
- Browser demonstration mode: Verified
- Automatic scrolling: Verified

The successful browser demonstration scenario was also executed independently and verified.

## Test Reports

Gradle automatically generates an HTML test execution report after test execution.

Report location:

```text
build/reports/tests/test/index.html
```

### Open Report on Windows

```powershell
Invoke-Item .\build\reports\tests\test\index.html
```

### Open Report on macOS

```bash
open build/reports/tests/test/index.html
```

### Open Report on Linux

```bash
xdg-open build/reports/tests/test/index.html
```

The report provides:

- Total executed tests.
- Passed and failed test counts.
- Skipped tests.
- Execution duration.
- Package-level results.
- Class-level results.
- Individual test results.
- Failure details and stack traces when applicable.

JUnit XML test results are also generated at:

```text
build/test-results/test/
```

## CI/CD Integration

The project includes a GitHub Actions workflow for automated test execution.

Workflow location:

```text
.github/workflows/automation.yml
```

### Workflow Triggers

- Push to the configured main or master branch.
- Pull requests targeting the configured branches.
- Manual workflow execution.

### CI/CD Workflow

```text
Checkout Repository
        |
        v
    Setup Java 21
        |
        v
     Setup Chrome
        |
        v
Prepare Gradle Environment
        |
        v
 Execute Automation Tests
        |
        v
   Generate Test Reports
        |
        v
 Upload Report Artifacts
```

### CI/CD Features

- Automated Java and Chrome environment setup.
- Gradle dependency caching.
- Headless browser execution.
- Complete automation suite execution.
- Automated test report generation.
- Test report upload as a workflow artifact.
- Report availability even when test execution fails.

Tests run sequentially because the mock server uses static lifecycle state.

### CI/CD Status

The GitHub Actions workflow has been successfully executed
and verified in the Ubuntu CI environment.

| Execution Metric | Result |
|---|---|
| CI Platform | GitHub Actions |
| Operating System | Ubuntu |
| Java Version | 21 |
| Browser | Google Chrome |
| Execution Mode | Headless |
| Total Tests | 18 |
| Passed | 18 |
| Failed | 0 |
| Skipped | 0 |
| Success Rate | 100% |
| Initial CI Build Duration | 56 seconds |
| Build Status | SUCCESSFUL |

All automated test scenarios passed successfully in both
the local Windows environment and the remote Ubuntu
CI environment.

[View GitHub Actions Execution](https://github.com/JoydutBag/oms-automation/actions)


## Test Strategy

Refer to [TEST_STRATEGY.md](TEST_STRATEGY.md) for the detailed test strategy.

The strategy covers:

- Testing objectives and scope.
- In-scope and out-of-scope functionality.
- Business-critical workflows.
- Risk-based testing and prioritization.
- Positive and negative scenarios.
- Boundary conditions and edge cases.
- Manual versus automated testing.
- Test pyramid approach.
- Test data and environment considerations.
- Future testing improvements.

The automation strategy prioritizes critical business workflows and API-level validation while maintaining focused UI coverage.

## AI Testing Approach

Refer to [AI_TESTING_APPROACH.md](AI_TESTING_APPROACH.md) for the proposed strategy to test AI-based systems.

The document covers:

- Testing non-deterministic AI outputs.
- Challenges compared to traditional software testing.
- Structural and semantic validation.
- Golden datasets.
- Repeated execution and output consistency.
- Evaluation metrics and acceptance thresholds.
- Human review.
- Hallucination detection.

The AI testing approach represents a documented testing strategy rather than an implemented AI automation suite.

## Architecture and Assumptions

- The OMS UI is a local static HTML and JavaScript application created for demonstration purposes.

- WireMock simulates the OMS backend API responses.

- WireMock scenarios model CREATED, CONFIRMED and PAYMENT_FAILED order states.

- Exact mock fixtures support Laptop with quantity 2 and Mobile with quantity 5.

- The mock API supports one order per configured scenario and is not intended to represent a general-purpose OMS backend.

- UI tests and API tests execute as independent testing layers.

- The UI is not directly integrated with the WireMock APIs or H2 database.

- H2 is used to demonstrate database data consistency validation.

- The database test writes a simulated record and compares it with API response data. This does not verify independent backend persistence.

- No real payment gateway or production database is integrated.

- Tests execute sequentially to avoid conflicts with shared mock server lifecycle state.

- Mock credentials and test data are used only for assessment purposes.

## Framework Highlights

- Modular and maintainable framework structure.
- Page Object Model design pattern.
- Reusable API client abstractions.
- Centralized test data management.
- Explicit waits for UI synchronization.
- Automatic browser scrolling.
- Configurable headless execution.
- Optional browser demonstration delays.
- Independent test scenarios.
- Stateful API mocking.
- Positive and negative test coverage.
- Simulated database validation.
- Proper JDBC resource management.
- Automated HTML test reporting.
- CI/CD workflow configuration.
- Documented test strategy and AI testing approach.

## Future Enhancements

The framework can be extended for production-level testing through the following improvements:

- Integrate the UI with actual backend APIs.
- Replace fixed mock fixtures with dynamic request-driven responses.
- Integrate with a real test database.
- Implement independent backend persistence validation.
- Add API schema validation.
- Add token expiry and authorization validation.
- Add duplicate order and payment idempotency scenarios.
- Add payment retry and timeout scenarios.
- Add concurrent order processing scenarios.
- Introduce isolated mock server instances for parallel execution.
- Extend cross-browser coverage.
- Add screenshot capture for failed UI tests.
- Integrate Allure reporting.
- Extend CI/CD execution and quality gates.
- Add performance and reliability testing for critical APIs.

## Conclusion

This assessment demonstrates a structured and reusable automation framework for a simplified Order Management System.

The implementation covers critical business workflows, API validation, negative scenarios, simulated database validation, automated reporting and CI/CD configuration.

The framework is designed to be easy to execute, maintain and extend while clearly documenting its assumptions and limitations.

All 18 automated test scenarios have been successfully verified in both the local Windows environment and the
GitHub Actions Ubuntu CI environment, achieving a 100% test success rate.
