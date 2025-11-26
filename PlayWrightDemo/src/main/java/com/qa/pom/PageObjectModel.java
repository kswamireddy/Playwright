package com.qa.pom;

import java.util.List;
import com.microsoft.playwright.Page;

public class PageObjectModel {
	private Page page;

	private String Search = "input[name= search]";
	private String Searchbutton = "div#search button";
	private String Mackbookair = "//a[text() = 'MacBook Air']";
	private String Mackbookimg = "(//a[@title='MacBook Air']//img)[1]";
	private String Closebutton = "//button[@title='Close (Esc)']";
	private String InputValue = "//label[text()='Qty']/following::input[@value='1'][1]";
	private String addtocart = "//button[@ id= 'button-cart']";
	private String itemcart = "//div[@id= 'cart']";
	private String viewcart = "//strong[normalize-space()='View Cart']";
	private String ProductName = "(//a[text() = 'MacBook Air'])[2]";
	private String Couponcode = "//a[text() = 'Use Coupon Code ']";
	private String Couponcodevalue = "//input[@id='input-coupon']";
	private String ApplyCoupon = "//input[@id='button-coupon']";
	private String ExpectedErrMsg = "//div[text() = ' Warning: Coupon is either invalid, expired or reached its usage limit!']";
	private String EstimateShipping = "//a[text() = 'Estimate Shipping & Taxes ']";
	private String countryfield = "//select[@id='input-country']";
	private String RegionValue = "//select[@id='input-zone']";
	private String Postcode = "#input-postcode";
	private String Getquote = "#button-quote";
	private String radiobutton = "//input[@name='shipping_method']";
	private String button = "//button[text() = 'Cancel']";
	private String MyAccount = "//a[@title='My Account']";
	private String Registration = "//a[text() = 'Register']";
	private String firstname = "#input-firstname";
	private String lastname = "#input-lastname";
	private String email = "#input-email";
	

	public PageObjectModel(Page page) {
		this.page = page;
	}

	public String title() {
		return page.title();
	}

	public String Url() {
		return page.url();
	}

	public void SearchProduct(String product) {
		page.fill(Search, product);

	}

	public void searchbutton() {
		page.hover(Searchbutton);
		page.click(Searchbutton);
	}

	public void macbookair() {
		page.click(Mackbookair);
	}

	public void MackbookImg() {
		page.hover(Mackbookimg);
		page.isVisible(Mackbookimg);
		page.click(Mackbookimg);
	}

	public void CloseButton() {
		page.click(Closebutton);
	}

	public void Inputfield() {
		page.fill(InputValue, "2");
	}

	public void AddToCart() {
		page.click(addtocart);
	}

	public void ItemCart() {
		page.click(itemcart);
	}

	public void viewcart() {
		page.click(viewcart);
	}

	public void compareText() {
		String Actual = page.textContent(Mackbookair);
		String Expected = page.textContent(ProductName);
		if (Actual.equalsIgnoreCase(Expected)) {
			System.out.println("Products are Matched");
		} else {
			System.out.println("Products are not Matched");
		}
	}

	public void CouponCode() {
		page.click(Couponcode);
	}

	public void couponcodevalue() {
		page.fill(Couponcodevalue, "ASAP0909");
	}

	public void ApplyCouponbutton() {
		page.click(ApplyCoupon);
	}

	public void ErrorMessage() {
		String Actual = " Warning: Coupon is either invalid, expired or reached its usage limit!×";
		String Expected = page.textContent(ExpectedErrMsg);
		System.out.println(Expected);
		if (Actual.equalsIgnoreCase(Expected)) {
			System.out.println("Error message is displayed");
		} else {
			System.out.println("Error Message is not displayed");
		}
	}

	public void EstimateShipping() {
		page.click(EstimateShipping);
	}

	public void Countryvalue() throws InterruptedException {
		 List<String> value =  page.selectOption(countryfield, "99");
		 System.out.println(value);
		
	}
	
	public void Regionvalue() {
		page.selectOption(RegionValue, "1476");
		//page.waitForTimeout(10000);
	}
	
	public void Postalcode() {
		page.fill(Postcode, "984657");
	}
	
	public void GetQuote() {
		page.click(Getquote);
	}
	
	public void Button() {
		page.click(radiobutton);
		page.click(button);
	}

	public void MyAccount() {
		page.click(MyAccount);
	}
	
	public void Registration() {
		page.click(Registration);
	}
	
	public void firstname() {
		page.fill(firstname, "Surendra");
		//page.waitForTimeout(10000);
	}
	
	public void lastname() {
		page.fill(lastname, "Nayak");
	}
	
	public void email() {
		page.fill(email, "surendera.n@gmail.com");
	}
	
	
	
	
}
