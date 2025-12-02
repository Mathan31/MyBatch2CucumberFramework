package steps;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EbayProductSearch {
	
	public static WebDriver driver;
	public static String sURL = "https://www.ebay.com/";
	public static int iBrowserType = 5; // 1-chrome,2-edge,3-firefox,4-safari

	

	// Cucumber Expression
	@Given("I invoke Browser by providing options {int}")
	public void i_invoke_browser_by_providing_options(int iBrowserType) {
		switch (iBrowserType) {
		case 1:
			System.out.println("User option is : " + iBrowserType + ",so invoking chrome browser");
			driver = new ChromeDriver();
			break;
		case 2:
			System.out.println("User option is : " + iBrowserType + ",so invoking edge browser");
			driver = new EdgeDriver();
			break;
		case 3:
			System.out.println("User option is : " + iBrowserType + ",so invoking firefox browser");
			driver = new FirefoxDriver();
			break;
		default:
			System.out.println("User option is wrong : " + iBrowserType + ",so invoking the default chrome browser");
			driver = new ChromeDriver();
			break;
		}
		// To maximize the browser
				driver.manage().window().maximize();
				// To Delete the cookies
				driver.manage().deleteAllCookies();
	}
	
	
	
	@Given("Navigate to Ebay Url")
	public void navigate_to_ebay_url() {
		driver.navigate().to(sURL);
		String windowHandle = driver.getWindowHandle();
		System.out.println("Window ID : " + windowHandle);
		// First Synchronized method
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		// Second Synchronized method
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// To get the title
				String title = driver.getTitle();
				System.out.println("Title is : " + title);
				// To get the page url
				String currentUrl = driver.getCurrentUrl();
				System.out.println("Current URL is : " + currentUrl);
	}

	
	
	@When("I Entered the product name as {string} and the Product Catagory as {string}")
	public void i_entered_the_product_name_as_and_the_product_catagory_as(String prodName, String prodCatagory) {
		WebElement oSearch,oDropDown;
		oSearch = driver.findElement(By.id("gh-ac"));
		oSearch.sendKeys(prodName);
		
		oDropDown = driver.findElement(By.id("gh-cat"));
		Select oSelect = new Select(oDropDown);
		oSelect.selectByVisibleText(prodCatagory);
	}
	
	@When("^I Entered the multiple product name as ([^0-9]+) and the multiple Product Catagory as ([^0-9]+)$")
	public void i_entered_the_multiple_product_name_as_and_the_multiple_product_catagory_as(String prodName, String prodCatagory) {
		WebElement oSearch,oDropDown;
		oSearch = driver.findElement(By.id("gh-ac"));
		oSearch.sendKeys(prodName);
		
		oDropDown = driver.findElement(By.id("gh-cat"));
		Select oSelect = new Select(oDropDown);
		oSelect.selectByVisibleText(prodCatagory);
	}
	

	@When("I Entered the multiple product name and Product Catagory as datatable map")
	public void i_entered_the_multiple_product_name_and_product_catagory_as_datatable_map(DataTable dataTable) {
		List<Map<String, String>> asMaps = dataTable.asMaps();
		for (Map<String, String> map : asMaps) {
			String productName = map.get("productName");
			String productCatagory = map.get("productCatagory");
			WebElement oSearch,oDropDown;
			oSearch = driver.findElement(By.id("gh-ac"));
			oSearch.clear();
			oSearch.sendKeys(productName);
			
			oDropDown = driver.findElement(By.id("gh-cat"));
			Select oSelect = new Select(oDropDown);
			oSelect.selectByVisibleText(productCatagory);
		}
	}




	@When("I clicked on Submit button")
	public void i_clicked_on_submit_button() {
		WebElement oSubmit;
		oSubmit = driver.findElement(By.id("gh-search-btn"));
		oSubmit.submit();
	}
	

	@Then("I should able to see the search results")
	public void i_should_able_to_see_the_search_results() {
		WebElement oResult;
		oResult = driver.findElement(By.xpath("(//h1[@class='srp-controls__count-heading']/span)[1]"));
		String sResult = oResult.getText();
		System.out.println("Result is : "+sResult);
		sResult = sResult.replaceAll("[^0-9]", "");
		System.out.println("Result after Replace is : "+sResult);
	}

	@Then("Validat the result")
	public void validat_the_result() {
		WebElement oResult;
		oResult = driver.findElement(By.xpath("(//h1[@class='srp-controls__count-heading']/span)[1]"));
		String sResult = oResult.getText();
		System.out.println("Result is : "+sResult);
		sResult = sResult.replaceAll("[^0-9]", "");
		System.out.println("Result after Replace is : "+sResult);
		int iResult = Integer.parseInt(sResult);
		if(iResult > 0) {
			System.out.println("Results are existing, So getting all the result name");
		}else {
			System.out.println("Results are not existing.");
		}
	}
	
	@Then("Quit the browser")
	public void quit_the_browser() {
		driver.quit();
	}
	

}
