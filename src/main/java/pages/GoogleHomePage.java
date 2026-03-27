package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class GoogleHomePage {

    private final WebDriver driver;
    private final By searchBox = By.name("q");

    public GoogleHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToHomePage() {
        driver.get("https://www.google.com");
    }

    public void search(String keyword) {
        WebElement box = driver.findElement(searchBox);
        box.sendKeys(keyword);
        box.submit();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}