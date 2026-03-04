# Amazon Test Automation Framework

End-to-end test automation framework for Amazon.in using **Java + Playwright** with **Page Object Model** design pattern.

## Tech Stack

- Java 17
- Playwright 1.48.0
- TestNG 7.10.2
- Gson 2.11.0
- Maven

## Project Structure

```
src/
├── main/java/com/automation/
│   ├── config/          # ConfigReader - loads config.properties
│   ├── factory/         # PlaywrightFactory - browser setup & teardown
│   ├── pages/           # Page Objects (HomePage, SearchResultsPage, ProductPage, CartPage)
│   ├── testdata/        # TestData POJO & TestDataProvider (JSON loader)
│   └── utils/           # WaitHelper, PopupHandler
├── main/resources/
│   ├── config.properties  # Browser & environment config
│   └── testdata/          # JSON test data files
└── test/java/com/automation/
    ├── base/            # BaseTest - browser lifecycle
    └── tests/           # Test classes
```

## Test Scenario

| Step | Description |
|------|-------------|
| 1 | Go to Amazon.in |
| 2 | Search for product |
| 3 | Verify search produces results |
| 4 | Select product by name |
| 5 | Verify Product page opens |
| 6 | Select Quantity |
| 7 | Click "Add to Cart" |
| 8 | Verify Cart Subtotal and price |
| 9 | Click "Go to Cart" |
| 10 | Verify Shopping Cart opens |
| 11 | Verify cart items (name + quantity) |

## Setup

### Prerequisites

- Java 17+
- Maven 3.8+

### Install Playwright Browsers

```bash
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
```

### Run Tests

```bash
mvn clean test
```

## Test Data

Test data is stored as JSON files in `src/main/resources/testdata/`. Example:

```json
{
  "testName": "HP Smart Tank 589 - Add to Cart",
  "searchTerm": "HP smart tank",
  "minSearchResultCount": 1,
  "productNameContains": "Smart Tank 589",
  "quantity": 2,
  "expectedCartQuantity": 2,
  "cartItemNameContains": "Smart Tank 589"
}
```

To add a new test scenario, create a new JSON file and add its path to the `@DataProvider` in `AddToCartTest.java`.

## Configuration

Edit `src/main/resources/config.properties`:

| Property | Description | Default |
|----------|-------------|---------|
| browser | Browser type (chromium/firefox/webkit) | chromium |
| headless | Run headless | false |
| slowMotion | Slow down actions (ms) | 0 |
| base.url | Target URL | https://www.amazon.in |
| default.timeout | Element timeout (ms) | 30000 |
| navigation.timeout | Page load timeout (ms) | 60000 |

## Key Design Decisions

- **XPath locators** throughout all page objects
- **JSON-based test data** with TestNG `@DataProvider` for data-driven testing
- **Click-based navigation** — all interactions use actual clicks, no direct URL navigation
- **Sponsored result filtering** — skips Amazon sponsored results (uses `/sspa/click?` URLs)
- **DOMCONTENTLOADED** wait strategy — Amazon never reaches NETWORKIDLE due to analytics
- **Browser maximized** — launches with `--start-maximized` for full screen execution
