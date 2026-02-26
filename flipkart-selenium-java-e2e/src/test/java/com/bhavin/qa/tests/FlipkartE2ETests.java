
package com.bhavin.qa.tests;

import com.bhavin.qa.pages.CartPage;
import com.bhavin.qa.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlipkartE2ETests extends BaseTest {

  @Test
  public void e2e_search_addToCart() {
    CartPage cart = new HomePage()
        .closeLoginIfShown()
        .search("iphone 15")
        .openFirstProduct()
        .addToCart();

    int count = cart.itemCount();
    Assert.assertTrue(count >= 1, "Expected at least 1 item in cart");
  }
}
