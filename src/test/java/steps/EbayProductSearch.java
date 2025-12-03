package steps;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import base.PicoTestContext;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.EbayHomePage;

public class EbayProductSearch {
	
	public WebDriver driver;
	private EbayHomePage ebayHomePage;
	
	public EbayProductSearch(PicoTestContext picoTestContext) {
		ebayHomePage = picoTestContext.getPageObjectManager().getEbayHome();
	}
	
	
	@Given("Navigate to Ebay Url")
	public void navigate_to_ebay_url() {
		ebayHomePage.navigateToEbay();
	}

	
	
	@When("I Entered the product name as {string} and the Product Catagory as {string}")
	public void i_entered_the_product_name_as_and_the_product_catagory_as(String prodName, String prodCatagory) {
		ebayHomePage.enterSearchText(prodName);
		ebayHomePage.selectProdCatagory(prodCatagory);
	}
	
	@When("^I Entered the multiple product name as ([^0-9]+) and the multiple Product Catagory as ([^0-9]+)$")
	public void i_entered_the_multiple_product_name_as_and_the_multiple_product_catagory_as(String prodName, String prodCatagory) {
		ebayHomePage.enterSearchText(prodName);
		ebayHomePage.selectProdCatagory(prodCatagory);
	}
	

	@When("I Entered the multiple product name and Product Catagory as datatable map")
	public void i_entered_the_multiple_product_name_and_product_catagory_as_datatable_map(DataTable dataTable) {
		List<Map<String, String>> asMaps = dataTable.asMaps();
		for (Map<String, String> map : asMaps) {
			String productName = map.get("productName");
			String productCatagory = map.get("productCatagory");
			ebayHomePage.enterSearchText(productName);
			ebayHomePage.selectProdCatagory(productCatagory);
		}
	}

	@When("I clicked on Submit button")
	public void i_clicked_on_submit_button() {
		ebayHomePage.clickOnSearchButton();
	}

	@Then("I should able to see the search results")
	public void i_should_able_to_see_the_search_results() {
		String sResult = ebayHomePage.getSearchResult();
		System.out.println("Result is : "+sResult);
		sResult = sResult.replaceAll("[^0-9]", "");
		System.out.println("Result after Replace is : "+sResult);
	}

	@Then("Validat the result")
	public void validat_the_result() {
		String sResult = ebayHomePage.getSearchResult();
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
	
}
