
package com.bhavin.qa.pages;

import org.openqa.selenium.By;

public class CartPage extends BasePage {

  private final By cartItems = By.cssSelector("div._2nQDXZ");

  public int itemCount() {
    return driver().findElements(cartItems).size();
  }
}
