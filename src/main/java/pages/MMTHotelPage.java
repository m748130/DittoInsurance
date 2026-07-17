package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MMTHotelPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Hardened Application Locators
    private By closeModal = By.xpath("//span[contains(@class, 'close')] | //span[@class='commonModal__close']");
    private By hotelMenu = By.xpath("//a[contains(@href, '/hotels/') or .//span[text()='Hotels']]");
    private By cityTrigger = By.xpath("//input[@id='city']");
    private By cityInput = By.xpath("//input[@placeholder='Where do you want to stay?']");
    private By citySuggestion = By.xpath("//li[contains(@id, 'react-autowhatever-1-section-0-item-0')]");
    private By searchButton = By.id("hsw_search_button");
    private By hotelNames = By.xpath("//span[@id='hlistpg_hotel_name']");

    public MMTHotelPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openSite() {
        driver.get("https://makemytrip.com");
        closeInitialModal();
    }

    private void closeInitialModal() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(closeModal));
            WebElement closeButton = driver.findElement(closeModal);
            if (closeButton.isDisplayed()) {
                closeButton.click();
            }
        } catch (Exception e) {
            try {
                driver.findElement(By.xpath("//body")).click();
            } catch (Exception ex) {
                // No modal or intercepting panels present
            }
        }
    }

    public void navigateToHotels() {
        wait.until(ExpectedConditions.elementToBeClickable(hotelMenu)).click();
    }

    public void selectCity(String cityName) {
        wait.until(ExpectedConditions.elementToBeClickable(cityTrigger)).click();
        WebElement inputField = wait.until(ExpectedConditions.visibilityOfElementLocated(cityInput));
        inputField.sendKeys(cityName);
        wait.until(ExpectedConditions.elementToBeClickable(citySuggestion)).click();
    }

    public void selectCurrentDate() {
        String todayDateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("E MMM dd yyyy"));
        By todayLocator = By.xpath("//div[@aria-label='" + todayDateStr + "']");
        wait.until(ExpectedConditions.elementToBeClickable(todayLocator)).click();
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public List<String> getAllHotelNames() {
        wait.until(ExpectedConditions.presenceOfElementLocated(hotelNames));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        List<String> names = new ArrayList<>();
        
        // Scroll 3 times to trigger dynamic dynamic-load payloads
        for (int i = 0; i < 3; i++) {
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            try { Thread.sleep(1500); } catch (InterruptedException e) { }
        }

        List<WebElement> elements = driver.findElements(hotelNames);
        for (WebElement el : elements) {
            if (!el.getText().isEmpty() && !names.contains(el.getText())) {
                names.add(el.getText());
            }
        }
        return names;
    }
}
