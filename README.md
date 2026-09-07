# Automationweb_2026 - POM version

This version reorganizes the Selenium exercises into Page Object Model structure.

- `src/main/java/base/BasePage.java`: common page actions/waits
- `src/test/java/base/BaseTest.java`: WebDriver setup/teardown
- `src/main/java/pages/`: page objects and locators
- `src/test/java/tests/`: TestNG test cases
- `src/main/java/utils/`: reusable utilities
- `testng.xml`: Maven/TestNG suite

Run from the project root:

```powershell
mvn clean test
```

Note: the original standalone Java exercises were converted where POM applies. Pure Java collections code remains a simple TestNG demo because it has no web page to model.
