
package com.bhavin.qa.driver;

import com.bhavin.qa.config.ConfigLoader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {
  private DriverFactory() {}

  public static WebDriver create() {
    WebDriverManager.chromedriver().setup();
    ChromeOptions opt = new ChromeOptions();
    opt.addArguments("--window-size=1440,900");
    opt.addArguments("--disable-notifications");
    if (ConfigLoader.get().headless()) opt.addArguments("--headless=new");
    return new org.openqa.selenium.chrome.ChromeDriver(opt);
  }
}
