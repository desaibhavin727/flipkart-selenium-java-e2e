
package com.bhavin.qa.pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

  private final By loginModalClose = By.cssSelector("button._2KpZ6l._2doB4z, button._2doB4z");
  private final By searchBox = By.name("q");
  private final By searchSubmit = By.cssSelector("button[type='submit']");

  public HomePage closeLoginIfShown() {
    if (isPresent(loginModalClose)) click(loginModalClose);
    return this;
  }

  public SearchResultsPage search(String query) {
    closeLoginIfShown();
    type(searchBox, query);
    click(searchSubmit);
    return new SearchResultsPage();
  }
}
