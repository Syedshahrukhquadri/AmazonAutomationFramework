package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
	
	
    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    
    }
	
	By item= By.xpath("(//input[@id='add-to-cart-button'])[2]");
	
	By cartConfirmation = By.id("NATC_SMART_WAGON_CONF_MSG_SUCCESS");
	
	By cartbutton = By.xpath("(//input[@class='a-button-input'][@type='submit'])[6]");
	
	By cart = By.id("nav-cart");
	
	By decrease= By.xpath(("(//span[@data-a-selector='decrement-icon'])[1]"));
	
	By buy = By.xpath("//input[@name='proceedToRetailCheckout']");
	
	public void productPage() {		
		
		wait.until(
			    ExpectedConditions.elementToBeClickable(item)
			).click();
	}

	public boolean isAddedToCart() {

	    return wait.until(ExpectedConditions.visibilityOfElementLocated(cartConfirmation)).isDisplayed();
	}
		
	public void cartbutton() {
		
	System.out.println(driver.getTitle());
			System.out.println(driver.getCurrentUrl());

	    wait.until(
	        ExpectedConditions.elementToBeClickable(cartbutton)
	    ).click();

	}
	
	public boolean isProductInCart() {

	    boolean productPresent =
	            driver.getPageSource().contains("Samsung")
	            && driver.getPageSource().contains("S25");

	    return productPresent;
	}
		
	public void cart() {
		
		wait.until(
			    ExpectedConditions.elementToBeClickable(cart)
			).click();
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());

		
		
	}
	
	public void decreasecart() {
		
		driver.findElement(decrease).click();
	}
	
	public void buyitem() {
		
		driver.findElement(buy).click();
	}
	
	public String itemdecrease() {
		
		return driver.findElement(decrease).getText();
	}

}
