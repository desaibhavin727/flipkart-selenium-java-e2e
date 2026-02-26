
package com.bhavin.qa.pages;

import org.openqa.selenium.By;

public class SearchResultsPage extends BasePage {

  private final By firstProduct = By.cssSelector("a.IRpwTa, a.s1Q9rs");

  public ProductPage openFirstProduct() {
    click(firstProduct);
    return new ProductPage();
  }
}
