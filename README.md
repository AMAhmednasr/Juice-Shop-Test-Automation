# OWASP Juice Shop – UI & API Test Automation Framework

An end-to-end test automation framework for [OWASP Juice Shop](https://owasp.org/www-project-juice-shop/), developed using Java, Selenium WebDriver, Rest Assured, and TestNG.

The project focuses on automating critical e-commerce workflows through UI and API testing, including user registration, authentication, product search, shopping basket management, price calculations, and end-to-end checkout.

The framework follows a reusable and maintainable architecture with Page Object Model (POM), centralized test data, reusable utilities, logging, screenshots, screen recording, and Allure reporting.

---

## 1. Project Overview

The framework covers two main testing areas:

**UI Automation**
- User Registration.
- Login with Valid and Invalid Credentials.
- Product Search.
- Add Products to Basket.
- Basket Management and Price Calculations.
- End-to-End Checkout.
- Address and Payment Management.

**API Automation**
- User Registration.
- User Authentication.
- Authentication Token Retrieval.
- Product Search.
- Basket ID Retrieval.
- Add Product to Basket.
- Positive and Negative API Testing.

---

## 2. Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Selenium WebDriver | UI Automation |
| Rest Assured | REST API Automation |
| TestNG | Test Execution and Assertions |
| Maven | Build and Dependency Management |
| Allure Reports | Test Reporting |
| Log4j2 | Logging |
| Jackson | JSON Processing |
| Apache POI | Excel Test Data Handling |
| Git & GitHub | Version Control |
| GitHub Actions | CI/CD Automation |
| Dependabot | Dependency Updates |
| IntelliJ IDEA | Development Environment |

---

## 3. Why I Chose This Tech Stack

**Java**
- Object-oriented programming.
- Reusable and maintainable code.
- Strong ecosystem for automation testing.

**Selenium WebDriver**
- Automates browser interactions.
- Supports cross-browser testing.
- Suitable for end-to-end UI testing.

**Rest Assured**
- Simplifies REST API automation.
- Supports HTTP methods, headers, authentication, and JSON validation.
- Provides readable request and response specifications.

**TestNG**
- Supports test dependencies and execution groups.
- Provides assertions and test lifecycle annotations.
- Organizes smoke and regression testing.

**Maven**
- Centralized dependency management.
- Simplifies project builds and test execution.

**Allure Reports**
- Provides detailed test execution reports.
- Displays test results, execution steps, and failure information.

**Log4j2**
- Centralized execution logging.
- Helps identify errors and debugging issues.

**GitHub Actions**
- Automates test execution through CI workflows.
- Supports scheduled and event-triggered execution.

**Dependabot**
- Helps monitor dependencies and identify available updates.

---

## 4. Project Setup

### Prerequisites

Make sure the following tools are installed:

- Java JDK 21+
- Apache Maven 3.9+
- IntelliJ IDEA or another Java IDE.
- Git.
- Google Chrome, Microsoft Edge, or Firefox.
- Allure Commandline (for generating and viewing reports).

### 4.1 Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

### 4.2 Navigate to the Project

```bash
cd juiceshop1
```

### 4.3 Install Dependencies

```bash
mvn clean install
```

### 4.4 Configure the Environment

Update the configuration files under:

```text
src/main/resources/
```

Important configuration files:

| File | Purpose |
|---|---|
| `environment.properties` | Environment configuration |
| `webapp.properties` | Application URL configuration |
| `allure.properties` | Allure reporting configuration |
| `log4j2.properties` | Logging configuration |
| `waits.properties` | Explicit wait configuration |
| `video.properties` | Screen recording configuration |
| `seleniumGrid.properties` | Selenium Grid configuration |
| `db.properties` | Database configuration, if required |

Make sure the Juice Shop application is running and accessible before executing the tests.

---

## 5. How to Run

### Run All Tests

```bash
mvn clean test
```

### Run Smoke Tests

```bash
mvn clean test -Dgroups=smoke
```

### Run Regression Tests

```bash
mvn clean test -Dgroups=regression
```

### Run Tests Using TestNG Suite

```bash
mvn clean test -Dsurefire.suiteXmlFiles=groups.xml
```

### Generate Allure Report

The project stores Allure execution results under `test-output/allure-results`.

```bash
allure serve test-output/allure-results
```

To generate a static report:

```bash
allure generate test-output/allure-results --clean -o test-output/full-report
```

---

## 6. Project Structure

```text
juiceshop1/
│
├── .github/
│   ├── dependabot.yml
│   └── workflows/
│       └── E2E Regression Pipline.yml
│
├── src/
│   │
│   ├── main/
│   │   │
│   │   ├── java/com/juiceshop/
│   │   │   │
│   │   │   ├── apis/
│   │   │   │   ├── Builder.java
│   │   │   │   └── UserManagmentAPI.java
│   │   │   │
│   │   │   ├── drivers/
│   │   │   │   ├── AbsrtactDriver.java
│   │   │   │   ├── Browser.java
│   │   │   │   ├── ChromeFactory.java
│   │   │   │   ├── EdgeFactory.java
│   │   │   │   ├── FirefoxFactory.java
│   │   │   │   ├── GUIDriver.java
│   │   │   │   ├── SafariFactory.java
│   │   │   │   └── WebDriverProvider.java
│   │   │   │
│   │   │   ├── listeners/
│   │   │   │   └── TestNGListeners.java
│   │   │   │
│   │   │   ├── media/
│   │   │   │   ├── ScreenRecordManager.java
│   │   │   │   └── ScreenshotsManager.java
│   │   │   │
│   │   │   ├── pages/
│   │   │   │   ├── AddNewAddressPage.java
│   │   │   │   ├── BasketPage.java
│   │   │   │   ├── CheckoutPage.java
│   │   │   │   ├── DeliveryMethodPage.java
│   │   │   │   ├── HomePage.java
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── OrderConfirmationPage.java
│   │   │   │   ├── OrderSummaryPage.java
│   │   │   │   ├── PaymentPage.java
│   │   │   │   ├── RegisterPage.java
│   │   │   │   │
│   │   │   │   └── components/
│   │   │   │       └── WelcomeComponent.java
│   │   │   │
│   │   │   ├── utils/
│   │   │   │   ├── TerminalUtils.java
│   │   │   │   ├── TimeManager.java
│   │   │   │   ├── WaitManager.java
│   │   │   │   │
│   │   │   │   ├── actions/
│   │   │   │   │   ├── AlertActions.java
│   │   │   │   │   ├── BrowserActions.java
│   │   │   │   │   ├── ElementActions.java
│   │   │   │   │   └── FrameActions.java
│   │   │   │   │
│   │   │   │   ├── dataReader/
│   │   │   │   │   ├── ExcelReader.java
│   │   │   │   │   ├── JsonReader.java
│   │   │   │   │   └── PropertyReader.java
│   │   │   │   │
│   │   │   │   ├── logs/
│   │   │   │   │   └── LogsManager.java
│   │   │   │   │
│   │   │   │   └── report/
│   │   │   │       ├── AllureAttachmentManager.java
│   │   │   │       ├── AllureBinaryManager.java
│   │   │   │       ├── AllureConstant.java
│   │   │   │       ├── AllureEnvironmentManager.java
│   │   │   │       └── AllureReportGenerator.java
│   │   │   │
│   │   │   ├── validation/
│   │   │   │   ├── BaseAssertion.java
│   │   │   │   ├── Validation.java
│   │   │   │   └── Verification.java
│   │   │   │
│   │   │   └── FileUtils.java
│   │   │
│   │   └── resources/
│   │       ├── allure.properties
│   │       ├── db.properties
│   │       ├── environment.properties
│   │       ├── log4j2.properties
│   │       ├── seleniumGrid.properties
│   │       ├── video.properties
│   │       ├── waits.properties
│   │       ├── webapp.properties
│   │       └── META-INF.services/
│   │           └── org.testng.ITestNGListeners
│   │
│   └── test/
│       │
│       ├── java/com/juiceshop/tests/
│       │   ├── BaseTest.java
│       │   │
│       │   ├── api/
│       │   │   ├── AddToBasketTestAPI.java
│       │   │   ├── LoginTestAPI.java
│       │   │   ├── ProductSearchTestAPI.java
│       │   │   └── RegisterTestAPI.java
│       │   │
│       │   └── ui/
│       │       ├── BasketCalculationsTest.java
│       │       ├── BasketTest.java
│       │       ├── CheckoutTest.java
│       │       ├── LoginTest.java
│       │       ├── ProductSearchTest.java
│       │       └── RegisterTest.java
│       │
│       └── resources/
│           ├── downloads/
│           └── test-data/
│               ├── add-to-basket-data.json
│               ├── basket-calculations-data.json
│               ├── basket-data.json
│               ├── checkoutData.json
│               ├── login-data.json
│               ├── payment-data.json
│               ├── product-search-data.json
│               └── register-data.json
│
├── .gitignore
├── groups.xml
├── pom.xml
└── README.md
```

### Main Components

| Component | Responsibility |
|---|---|
| `apis/` | Reusable REST API methods and request builders. |
| `drivers/` | Browser initialization and WebDriver management. |
| `pages/` | Page Object Model implementation. |
| `components/` | Reusable UI components. |
| `listeners/` | TestNG execution lifecycle and event handling. |
| `media/` | Screenshot capture and screen recording. |
| `utils/actions/` | Reusable browser and element interactions. |
| `utils/dataReader/` | JSON, Excel, and properties file readers. |
| `utils/logs/` | Centralized logging. |
| `utils/report/` | Allure reporting and attachment management. |
| `validation/` | Reusable assertions and verification methods. |
| `tests/ui/` | UI automation test classes. |
| `tests/api/` | API automation test classes. |
| `test-data/` | External JSON test data. |
| `.github/workflows/` | GitHub Actions CI workflow. |
| `.github/dependabot.yml` | Automated dependency update configuration. |
| `groups.xml` | TestNG group configuration. |
| `pom.xml` | Maven dependencies and build configuration. |

---

## 7. API Endpoints Used

The following endpoints are documented for the implemented API test scenarios.

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/Users/` | Register a new user. |
| POST | `/rest/user/login` | Authenticate an existing user. |
| GET | `/rest/basket/` | Retrieve the authenticated user's basket. |
| POST | `/api/BasketItems/` | Add a product to the basket. |

### Authentication

Authenticated API requests use Bearer Token authentication.

```http
Authorization: Bearer <AUTH_TOKEN>
```

### Add Product to Basket

**POST** `/api/BasketItems/`

Request Body:

```json
{
  "ProductId": 1,
  "BasketId": "BASKET_ID",
  "quantity": 1
}
```

The actual product ID, basket ID, and quantity are loaded from external test data and API responses.

---

## 8. UI Test Scenarios

The following scenarios cover the main e-commerce user journeys.

| Test ID | Test Scenario | Expected Results |
|---|---|---|
| UI-01 | Register a New User | Generate a unique email per run, answer the security question, verify successful registration feedback, and confirm that the new user can log in. |
| UI-02 | Login with Invalid Credentials | Verify that an appropriate error message is displayed and the user remains logged out. |
| UI-03 | Product Search | A known term (e.g., "apple") returns only matching products. A nonsense term returns no results. |
| UI-04 | Add Products to Basket | Add two different products, verify that the basket badge count updates, and confirm that both products appear in the basket. |
| UI-05 | Basket Calculations | Change the quantity of one item and remove another. Verify that the basket total equals the sum of price × quantity for the remaining items. |
| UI-06 | End-to-End Checkout | Log in, add an item, add a new address, select a delivery method, add a test payment card, place the order, and verify the order confirmation. |
| UI-07 | Product List Paging (Optional) | Change the items-per-page setting and verify that the displayed product count and pagination behavior are updated correctly. |

### UI Test Coverage

- User Registration and Authentication.
- Negative Login Validation.
- Product Search and Filtering.
- Shopping Basket Management.
- Basket Quantity and Price Calculations.
- End-to-End Checkout.
- Address and Payment Management.

---

## 9. API Test Scenarios

### User Management

| Test Case | Description | Type |
|---|---|---|
| Register User | Register a new user successfully. | Positive |
| Valid Login | Authenticate using valid credentials. | Positive |
| Retrieve Authentication Token | Retrieve and validate the authentication token. | Positive |

### Product Search

| Test Case | Description | Type |
|---|---|---|
| Search Existing Product | Verify that matching products are returned. | Positive |
| Search Non-Existing Product | Verify the response when no matching products exist. | Negative |

### Basket Management

| Test Case | Description | Type |
|---|---|---|
| Retrieve Basket ID | Retrieve the authenticated user's basket ID. | Positive |
| Add Product with Token | Add a product using a valid authentication token. | Positive |
| Add Product without Token | Verify that unauthenticated requests are rejected. | Negative |

---

## 10. Framework Features

### UI Automation
- Selenium WebDriver browser automation.
- Page Object Model (POM).
- Reusable page interactions and browser actions.
- Multiple browser factories.
- Explicit wait management.
- End-to-end e-commerce workflow testing.

### API Automation
- Rest Assured integration.
- Reusable API methods.
- Request and response validation.
- Bearer Token authentication.
- Positive and negative API testing.

### Data-Driven Testing
- External JSON test data.
- Excel data reading support.
- Centralized properties configuration.
- Dynamic email generation for registration.

### Test Organization
- TestNG annotations.
- Smoke and regression test groups.
- Test dependencies.
- Centralized BaseTest setup.

### Logging and Debugging
- Centralized Log4j2 logging.
- Request and response logging.
- Execution error tracking.
- Screenshots on test failures.
- Screen recording support.

### Reporting
- Allure test annotations.
- Execution steps and results.
- Screenshots and attachments.
- Environment information.
- Test execution history support.

---

## 11. CI/CD Integration

The project includes GitHub Actions and Dependabot configurations.

### GitHub Actions

Workflow location:

```text
.github/workflows/E2E Regression Pipline.yml
```

The workflow is designed to automate regression test execution through GitHub Actions.

### Dependabot

Configuration location:

```text
.github/dependabot.yml
```

Dependabot helps keep project dependencies updated and identifies available dependency updates.

---

## 12. Test Reporting

The framework uses Allure Reports to provide detailed test execution results.

Reports can include:

- Test case names and descriptions.
- Test execution status.
- Execution steps.
- Failure details.
- Screenshots.
- Screen recordings.
- Test metadata such as Epic, Feature, Story, Owner, and Severity.
- Environment information.

### Generate and View Reports

```bash
allure serve test-output/allure-results
```

### Report Output

```text
test-output/
├── allure-results/
├── full-report/
├── reports/
├── Logs/
├── screen-records/
└── screenshots/
```

---

## 13. Known Limitations

- The current implementation focuses on selected UI and API functionalities rather than complete application coverage.
- Product list pagination is optional and is not currently represented by a dedicated UI test class.
- Test execution depends on the availability of the Juice Shop application.
- Some test scenarios depend on successful execution of previous tests.
- Authentication tokens and basket IDs depend on API responses.
- Browser availability and compatibility may affect execution.
- Test data must be configured according to the target environment.
- Checkout testing uses test payment information and must not involve real payment details.
- Performance and security testing are not fully covered by the current implementation.

---

## 14. Future Improvements

- Expand UI and API endpoint coverage.
- Add comprehensive negative and boundary test scenarios.
- Implement API JSON Schema validation.
- Improve test independence and parallel execution.
- Enhance cross-browser testing.
- Integrate more CI/CD execution scenarios.
- Improve test data management.
- Add API performance testing using JMeter.
- Enhance Allure reporting and execution history.
- Add database validation where applicable.

---

## 15. Author

**Ahmed Abdelmoneim**

Software QA Engineer | UI & API Automation Testing

- GitHub: [AMAhmednasr](https://github.com/AMAhmednasr)

---

## Project Information

| Item | Details |
|---|---|
| Project | OWASP Juice Shop Test Automation |
| Application | OWASP Juice Shop |
| Programming Language | Java 21 |
| UI Automation | Selenium WebDriver |
| API Automation | Rest Assured |
| Test Framework | TestNG |
| Design Pattern | Page Object Model |
| Build Tool | Maven |
| Reporting | Allure Reports |
| Logging | Log4j2 |
| CI/CD | GitHub Actions |
| Version Control | Git & GitHub |

---

**Disclaimer:** This project is developed for educational and testing purposes using the OWASP Juice Shop application.
