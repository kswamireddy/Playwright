Feature: As I am a user i want to search the product in opencart application

  Scenario: To verify the functionality of Search bar
    Given User can launch the chrome browser
    When User enter product name in search bar
    Then Click on Search icon
    Then Click on macbook air text
    Then User can check the Macbook image is displayed
    When User enter Quantity in Input field
    Then User click on Add to cart button
    Then User can check the macbook added to cart
    Then User can click on Coupon code section
    When User enter code in coupon code field
    Then User click on Apply Coupon button
    Then User click on Estimate Shipping section
    Then User can select value from Country Dropdown
    Then User can select value from Region Dropdown
    When User can enter post code in code field
    Then Click on Get Quote button
    Then Click on Radio button thsn click on cancel button

  Scenario: To verify the functionality of login to opencart application
    Given User can launch the chrome browser
    Then User click on My Account text
    Then User click on Registration text
    When User enter text in firstname, lastname, email, Telephone fields
