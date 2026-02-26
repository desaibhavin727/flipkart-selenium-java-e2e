
package com.bhavin.qa.tests;

import com.bhavin.qa.config.ConfigLoader;
import com.bhavin.qa.driver.DriverFactory;
import com.bhavin.qa.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

  @BeforeMethod
  public void setup() {
    WebDriver d = DriverFactory.create();
    DriverManager.set(d);
    d.get(ConfigLoader.get().baseUrl());
  }

  @AfterMethod(alwaysRun = true)
  public void teardown() {
    WebDriver d = DriverManager.get();
    if (d != null) d.quit();
    DriverManager.unload();
  }
}
