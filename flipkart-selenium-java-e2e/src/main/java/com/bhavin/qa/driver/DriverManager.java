
package com.bhavin.qa.driver;

import org.openqa.selenium.WebDriver;

public final class DriverManager {
  private static final ThreadLocal<WebDriver> TL = new ThreadLocal<>();
  private DriverManager() {}
  public static WebDriver get() { return TL.get(); }
  public static void set(WebDriver d) { TL.set(d); }
  public static void unload() { TL.remove(); }
}
