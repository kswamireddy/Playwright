package OpencartLoginTest;

import com.microsoft.playwright.Page;
import com.qa.pagefactory.launchBrowser;
import com.qa.pom.PageObjectModel;

import io.cucumber.java.en.*;

public class LoginTest {
	launchBrowser launch;
	Page page;
	PageObjectModel pom;

	@Given("User can launch the chrome browser")
	public void User_can_launch_the_chrome_browser() {
		launch = new launchBrowser();
		page = launch.init_browser("chromium");
		pom = new PageObjectModel(page);
	}

	@When("User enter product name in search bar")
	public void user_enter_product_name_in_search_bar() {
		pom.SearchProduct("Macbook");
	}

	@Then("Click on Search icon")
	public void click_on_search_icon() {
		pom.searchbutton();
		page.evaluate("window.scrollTo(0, -500)");
		System.out.println("Page is Scrolled");
	}

	@Then("Click on macbook air text")
	public void Click_on_macbook_air_text() {
		pom.macbookair();
	}
	
	@Then ("User can check the Macbook image is displayed")
	public void User_can_check_the_Macbook_image_is_displayed() {
		pom.MackbookImg();
		pom.CloseButton();
	}
	
	@When ("User enter Quantity in Input field")
	public void User_enter_Quantity_in_Input_field() {
		pom.Inputfield();
	}
	
	@Then ("User click on Add to cart button")
	public void User_click_on_Add_to_cart_button() {
		pom.AddToCart();
	}
	
	@Then ("User can check the macbook added to cart")
	public void User_can_check_the_macbook_added_to_cart() {
		pom.ItemCart();
		pom.viewcart();
		pom.compareText();
	}
	
	@Then ("User can click on Coupon code section")
	public void User_can_click_on_Coupon_code_section() {
		pom.CouponCode();
	}
	
	@When("User enter code in coupon code field")
	public void User_enter_code_in_coupon_code_field() {
		pom.couponcodevalue();
	}
	
	@Then ("User click on Apply Coupon button")
	public void User_click_on_Apply_Coupon_button() {
		pom.ApplyCouponbutton();
		pom.ErrorMessage();
		page.evaluate("window.scrollTo(0, -600)");
	}
	
	@Then ("User click on Estimate Shipping section")
	public void User_click_on_Estimate_Shipping_section() {
		System.out.println("Page is Scrolled");
		pom.EstimateShipping();
	}
	
	@Then ("User can select value from Country Dropdown")
	public void User_can_select_value_from_Country_Dropdown() throws InterruptedException {
		pom.Countryvalue();
	}
	
	@Then ("User can select value from Region Dropdown")
	public void User_can_select_value_from_Region_Dropdown() {
		pom.Regionvalue();
	}
	
	@When ("User can enter post code in code field")
	public void User_can_enter_post_code_in_code_field() {
		pom.Postalcode();
	}
	
	@Then ("Click on Get Quote button")
	public void Click_on_Get_Quote_button() {
		pom.GetQuote();
	}
	
	@Then ("Click on Radio button thsn click on cancel button")
	public void Click_on_Radio_button_thsn_click_on_cancel_button() {
		pom.Button();
	}
	
	@Then ("User click on My Account text")
	public void User_click_on_My_Account_text() {
		//page.evaluate("window.scrollTo(700, 0");
		pom.MyAccount();
	}
	
	@Then ("User click on Registration text")
	public void User_click_on_Registration_text() {
		pom.Registration();
	}
	
	@When ("User enter text in firstname, lastname, email, Telephone fields")
	public void User_enter_text_in_firstname_lastname_email_Telephone_fields() {
		pom.firstname();
//		page.onDialog(dialog -> {
//			dialog.message();	
//		});
//		page.waitForDownload(()->{
//			page.click( null);
//		});
	}
}
