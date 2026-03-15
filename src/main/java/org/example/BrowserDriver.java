package org.example;

import org.openqa.selenium.WebDriver;

public class BrowserDriver {
    private final String PAGE_URL = "https://www.saucedemo.com/";
    public WebDriver driver;

    public void open() {
        String browser = System.getProperty("browser", "chrome");
        MyWebDriver myWebDriver = WebDriverFactory.getDriver(browser);
        driver = myWebDriver.getDriver();

        driver.manage().window().maximize();
        driver.get(PAGE_URL);
    }
}