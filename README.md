# OWASP Juice Shop – UI & API Test Automation

An automation framework for [OWASP Juice Shop](https://owasp.org/www-project-juice-shop/), developed using Java, Selenium WebDriver, Rest Assured, and TestNG.

The framework covers important e-commerce workflows through UI and API testing, including registration, login, product search, basket management, and checkout.

## 1. Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Selenium WebDriver | UI Automation |
| Rest Assured | API Automation |
| TestNG | Test Execution |
| Maven | Build Management |
| Allure Reports | Test Reporting |
| Log4j2 | Logging |
| Jackson | JSON Processing |
| Git & GitHub | Version Control |
| GitHub Actions | CI/CD |

### Why I Chose This Stack

- **Java:** Provides reusable and maintainable code.
- **Selenium:** Supports browser automation and cross-browser testing.
- **Rest Assured:** Makes API testing and response validation easier.
- **TestNG:** Supports test groups, assertions, and test organization.
- **Maven:** Manages dependencies and test execution.
- **Allure:** Provides detailed test reports.

## 2. Project Setup

### Prerequisites

- Java JDK 21+
- Maven 3.9+
- Git
- Docker
- Google Chrome or Microsoft Edge
- Allure Commandline

### Clone Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
cd juiceshop1
```

### Install Dependencies

```bash
mvn clean install
```

### Run OWASP Juice Shop

Pull the Docker image:

```bash
docker pull bkimminich/juice-shop
```

Start the application:

```bash
docker run --rm -p 3000:3000 bkimminich/juice-shop
```

Application URL:

```text
http://localhost:3000
```

### Configuration

Update the configuration files under:

```text
src/main/resources/
```

Important files:

- `environment.properties`
- `webapp.properties`
- `waits.properties`
- `allure.properties`
- `log4j2.properties`

## 3. How to Run Tests

Run all tests:

```bash
mvn clean test
```

Run Smoke tests:

```bash
mvn clean test -Dgroups=smoke
```

Run Regression tests:

```bash
mvn clean test -Dgroups=regression
```

Run using TestNG suite:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=groups.xml
```

### Allure Report

Generate and open the report:

```bash
allure serve test-output/allure-results
```

Generate a static report:

```bash
allure generate test-output/allure-results --clean -o test-output/full-report
```

## 4. Project Structure

```text
juiceshop1/
│
├── .github/
│   ├── dependabot.yml
│   └── workflows/
│
├── src/
│   ├── main/
│   │   ├── java/com/juiceshop/
│   │   │   ├── apis/
│   │   │   ├── drivers/
│   │   │   ├── listeners/
│   │   │   ├── media/
│   │   │   ├── pages/
│   │   │   ├── utils/
│   │   │   └── validation/
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       ├── java/com/juiceshop/tests/
│       │   ├── api/
│       │   └── ui/
│       │
│       └── resources/test-data/
│
├── Bug Evidence/
├── test-output/
├── .gitignore
├── pom.xml
└── README.md
```

### Main Components

| Component | Responsibility |
|---|---|
| APIs | Reusable API methods |
| Drivers | Browser initialization |
| Pages | Page Object Model |
| Listeners | Test execution events |
| Media | Screenshots and recordings |
| Utils | Reusable actions and utilities |
| Validation | Assertions and verification |
| Tests/UI | UI test cases |
| Tests/API | API test cases |
| Test Data | External JSON data |

## 5. API Endpoints Used

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/Users/` | Register a new user |
| POST | `/rest/user/login` | User authentication |
| GET | `/rest/basket/` | Retrieve user basket |
| GET | `/rest/products/search?q=apple` | Search products |
| POST | `/api/BasketItems/` | Add product to basket |

Authenticated requests use Bearer Token authentication.

Example:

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

Product ID and Basket ID are obtained dynamically from test data and API responses.

## 6. Test Coverage

### UI Automation

- User Registration.
- Login with Invalid Credentials.
- Product Search.
- Add Products to Basket.
- Basket Calculations.
- End-to-End Checkout.

### API Automation

- Register a New User.
- Login with Valid and Invalid Credentials.
- Product Search.
- Retrieve Basket ID.
- Add Product with Authentication Token.
- Add Product without Authentication Token.

## 7. Known Limitations

- The framework covers selected application functionalities, not the entire application.
- Product pagination is not currently covered by a dedicated test.
- Tests require the local Juice Shop application to be running.
- Checkout uses test payment information only.
- Some browser-specific behavior may affect test execution.
- Performance and security testing are outside the current scope.

## 8. Additional Documentation

- [Bug Reports](Bug_Reports.md)
- [Questions & Answers](Questions_Answers.md)

## 9. Author

**Ahmed Abdelmoneim**

Software QA Engineer | UI & API Automation Testing

- GitHub: [AMAhmednasr](https://github.com/AMAhmednasr)

---

**Disclaimer:** This project is developed for educational and functional testing purposes using OWASP Juice Shop.
