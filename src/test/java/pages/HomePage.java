
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By searchbox = By.xpath("//input[@id='twotabsearchtextbox']");

    By searchResults = By.xpath("//span[@class='a-color-state a-text-bold']");

    By firstob = By.xpath(
    	    "//span[text()='Galaxy S25 Ultra 5G AI Smartphone (Titanium Silverblue, 12GB RAM, 256GB Storage), 200MP Camera, 5000mAh Ultra Long Battery, QHD+ Dynamic AMOLED 2X, Galaxy AI, Knox Security, S Pen Included']"
    	);
    
    By productTitle = By.id("productTitle");
    
    // Click first product

    public void clickFirstProduct() {

        String parentWindow = driver.getWindowHandle();

        driver.findElement(firstob).click();

        wait.until(driver -> driver.getWindowHandles().size() > 1);

        for (String window : driver.getWindowHandles()) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);
                break;
            }
        }

        System.out.println("Product Page Title: " + driver.getTitle());
    }

public String getProductTitle() {

    return wait.until(
        ExpectedConditions.visibilityOfElementLocated(productTitle)
    ).getText();
}


    // Get search result text
    public String getSearchResultText() {

        WebElement searchResulttext = wait.until(
            ExpectedConditions.visibilityOfElementLocated(searchResults)
        );

        String result = searchResulttext.getText();

        return result;
    }
  
    // Search product
    public void searchproduct(String brand, String category) {

        WebElement box = wait.until(
            ExpectedConditions.visibilityOfElementLocated(searchbox)
        );

        box.sendKeys(brand);
        box.sendKeys(category);
        box.sendKeys(Keys.ENTER);
    }
}
