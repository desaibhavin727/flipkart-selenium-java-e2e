
package com.bhavin.qa.config;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigLoader {
  private static Config cfg;

  private ConfigLoader() {}

  public static Config get() {
    if (cfg == null) cfg = load();
    return cfg;
  }

  private static Config load() {
    Properties p = new Properties();
    try (InputStream is = ConfigLoader.class.getClassLoader().getResourceAsStream("config.properties")) {
      if (is == null) throw new RuntimeException("config.properties not found");
      p.load(is);
    } catch (Exception e) {
      throw new RuntimeException("Failed to load config", e);
    }
    return new Config(
        p.getProperty("baseUrl"),
        p.getProperty("browser", "CHROME"),
        Boolean.parseBoolean(p.getProperty("headless", "true")),
        Integer.parseInt(p.getProperty("explicitWaitSeconds", "12"))
    );
  }
