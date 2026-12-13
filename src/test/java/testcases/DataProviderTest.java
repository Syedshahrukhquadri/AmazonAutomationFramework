package testcases;

import org.testng.annotations.DataProvider;


public class DataProviderTest {
	
	@DataProvider(name = "searchData")
	public Object[][] getSearchData() {

	    return new Object[][] {
	        {"Samsung", "Mobiles"},
	        {"Apple", "iPhone"},
	        {"OnePlus", "Mobiles"}
	    };
	}



}
