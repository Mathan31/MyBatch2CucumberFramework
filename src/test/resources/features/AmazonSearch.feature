@Amazon @Complete
Feature: Amazon Search Validation

  Background: Pre-Condition for Amazon
    Given User should launch the chrome browser for Amazon
    And User should navigate to Amazon
	
	@Smoke @Regression
  Scenario: Search product using data table from feature file data for Amazon
    When User search with multiple products in Amazon called
      | ProdName | ProdCat                  |
      | Nokia    | search-alias=electronics |
      | Selenium | search-alias=stripbooks  |
    Then Validate the Amazon search result
    And Close the Amazon Chrome browser
