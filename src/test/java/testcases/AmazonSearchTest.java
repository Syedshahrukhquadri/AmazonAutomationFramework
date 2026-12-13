
package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.ProductPage;

public class AmazonSearchTest extends BaseClass {

    // Test 1: Existing Amazon cart test
    @Test
    public void searchAmazonProduct() throws InterruptedException {

        HomePage hmpg = new HomePage(driver);

        hmpg.searchproduct("Samsung", "Mobiles");

        String actualResult = hmpg.getSearchResultText();

        Assert.assertTrue(
            actualResult.toLowerCase().contains("mobiles"),
            "Search results heading does not contain mobiles"
        );

        hmpg.clickFirstProduct();
        hmpg.getProductTitle();

        ProductPage item1 = new ProductPage(driver);

        item1.productPage();

        Assert.assertTrue(item1.isAddedToCart(),
                "Product was not added to cart");

        System.out.println("Product successfully added to cart");

        item1.cartbutton();

        Assert.assertTrue(item1.isProductInCart(),
                "Product is not available in cart");

        System.out.println("Product successfully verified in cart");

        item1.cart();
        item1.decreasecart();
    }


    // Test 2: DataProvider search test
    @Test(dataProvider = "searchData",
    	      dataProviderClass = DataProviderTest.class)

    	public void verifyMultipleSearches(String brand, String category) {

    	    HomePage hmpg = new HomePage(driver);

    	    hmpg.searchproduct(brand, category);

    	    String actualResult = hmpg.getSearchResultText();
    	    
    	    System.out.println("Brand: " + brand);
    	    System.out.println("Category: " + category);
    	    System.out.println("Actual Result: " + actualResult);
  
    	    Assert.assertTrue(
    	    	    actualResult.toLowerCase().contains(brand.toLowerCase()),
    	    	    "Expected brand: " + brand + " but actual result heading was: " + actualResult
    	    	);

    	    System.out.println("Search completed for: " + brand + " " + category);
    	}
}
