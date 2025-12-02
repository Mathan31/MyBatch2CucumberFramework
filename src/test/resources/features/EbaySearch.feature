@Ebay @Complete
Feature: Ebay Search Page validation

  Background: Precondition to invoke browser and navigate to ebay
    Given I invoke Browser by providing options 2
    And Navigate to Ebay Url

  @Smoke @Sanity @Regression
  Scenario: Ebay Product Search by providing inputs as hardcoded value from Feature
    When I Entered the product name as "T-Shirt" and the Product Catagory as "Clothing, Shoes & Accessories"
    And I clicked on Submit button
    Then I should able to see the search results
    And Validat the result
    And Quit the browser

  
  @Regression
  Scenario Outline: Ebay Product Search by providing multiple inputs as hardcoded value from Feature
    When I Entered the multiple product name as <productName> and the multiple Product Catagory as <productCatagory>
    And I clicked on Submit button
    Then I should able to see the search results
    And Validat the result
    And Quit the browser
		
		@Regression @Example1
    Examples: 
      | productName | productCatagory |
      | Criket Bat  | Sporting Goods  |
      | Selenium    | Books           |

		                |
	
	@Sanity
  Scenario: Ebay Product Search by providing multiple inputs as hardcoded value from Feature
    When I Entered the multiple product name and Product Catagory as datatable map
      | productName | productCatagory |
      | Football    | Sporting Goods  |
      | Playwright  | Books           |
    And I clicked on Submit button
    Then I should able to see the search results
    And Validat the result
    And Quit the browser
