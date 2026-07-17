package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {

        if (driver == null) {

        	ChromeOptions options = new ChromeOptions();

        	options.addArguments("--disable-blink-features=AutomationControlled");
        	options.addArguments("--start-maximized");
        	options.addArguments("--disable-notifications");
        	options.addArguments("--remote-allow-origins=*");

        	driver = new ChromeDriver(options);
        }

        return driver;
    }

    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }

    }

}