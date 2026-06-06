Feature: Search and place the order for the products

Scenario:
search experince for product in both home page and offers page

Given User is on GreenCart landing Page
When User search with shotname "Tom" and extracted actual name of product
Then user searched for "Tom" shortname in offers page 
And validate product name in offers page matched with the HomePage

