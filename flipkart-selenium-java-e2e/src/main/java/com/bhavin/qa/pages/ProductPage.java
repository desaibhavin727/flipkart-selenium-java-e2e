
package com.bhavin.qa.pages;

import org.openqa.selenium.By;

public class ProductPage extends BasePage {

  private final By addToCartBtn = By.cssSelector("button._2KpZ6l._2U9uOA._3v1-ww");

  public CartPage addToCart() {
    click(addToCartBtn);
    return new CartPage();
  }
}
