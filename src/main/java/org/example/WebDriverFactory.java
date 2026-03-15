package org.example;

public class WebDriverFactory {
    public static MyWebDriver getDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "firefox":
                return new MyFirefoxDriver();
            case "chrome":
            default:
                return new MyChromeDriver();
        }
    }
}
