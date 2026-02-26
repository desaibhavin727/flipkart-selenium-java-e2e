
package com.bhavin.qa.pages;

import com.bhavin.qa.driver.DriverManager;
import org.openqa.selenium.*;

public abstract class BasePage {
  protected WebDriver driver() { return DriverManager.get(); }

  protected void click(By locator) {
    driver().findElement(locator).click();
  }

  protected void type(By locator, String value) {
    WebElement el = driver().findElement(locator);
    el.clear();
    el.sendKeys(value);
  }

  protected boolean isPresent(By locator) {
    return driver().findElements(locator).size() > 0;
  }
}
