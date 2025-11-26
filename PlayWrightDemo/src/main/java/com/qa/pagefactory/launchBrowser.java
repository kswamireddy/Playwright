package com.qa.pagefactory;

import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;

import java.nio.file.Path;
import java.nio.file.Paths;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;

public class launchBrowser {
	Playwright playwright;
	Browser browser;
	BrowserContext browsercontext;
	Page page;

	public Page init_browser(String BrowserName) {
		playwright = Playwright.create();

		switch (BrowserName.toLowerCase()) {
		case "chromium":
			browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;
		case "firefox":
			browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;
		case "safari":
			browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;
		case "chrome":
			browser = playwright.chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false));
			break;
		default:
			System.out.println("Please Provide valid browser name...!!!");
			break;
		}
		browsercontext = browser.newContext(new Browser.NewContextOptions().setRecordVideoDir(Paths.get("./My Videos")).setViewportSize(600, 600));		
		
		//Tracking for screenshots and snapshots
		/*
		 * browsercontext.tracing().start(new
		 * Tracing.StartOptions().setScreenshots(true).setSnapshots(true));
		 * browsercontext.tracing().stop(new
		 * Tracing.StopOptions().setPath(Paths.get("trace.zip")));
		 */
		page = browsercontext.newPage();
		page.navigate("https://naveenautomationlabs.com/opencart/");
		return page;
		

	}

}
