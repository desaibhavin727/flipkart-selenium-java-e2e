
# Flipkart E2E QA Automation (Selenium + Java + TestNG)

End-to-end UI automation framework showcasing:
- Page Object Model (POM)
- Thread-safe WebDriver manager
- Explicit waits (no Thread.sleep)
- Retry (limited) for flaky UI
- Screenshots on failure
- GitHub Actions CI

## Tech
Java 17, Selenium 4, TestNG, Maven, WebDriverManager

## Scenarios Automated
1) Home -> Search Product
2) PLP -> Open First Product
3) PDP -> Add to Cart
4) Cart -> Validate item exists

> Note: Flipkart production site may change frequently and may show bot protections. Tests are designed with defensive locators and waits but UI changes can require locator updates.

## Run locally
mvn clean test

## Config
Edit `src/test/resources/config.properties`
- baseUrl=https://www.flipkart.com
- headless=true/false
