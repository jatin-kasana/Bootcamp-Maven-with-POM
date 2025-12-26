package com.CoforgeTestAutomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MavenTestWithPOM {
	WebDriver driver;
	String ChromeBaseUrl = "https://www.selenium.com/downloads";
	String FirefoxBaseUrl = "https://www.hollandandbarrett.com";
	String EdgeBaseUrl = "https://testng.org";
	
	@Test(priority = 2)
	public void ChromeTest() {
		System.setProperty("webdriver.chrome.driver", "C:\\Selenium-Programs\\BootCampMavenIntegrationWithJenkinsDemo\\Chrome Web Drivers\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		String actualURL = "https://opensource-demo.orangehrmlive.com/";
		String expURL = driver.getCurrentUrl();
		
		
		if(actualURL.equals(expURL)) {
			System.out.println("Test Case : Passed" + "\nExpected: "+ expURL + "\nActual: "+ actualURL);
		}
		else {
			System.out.println("Test Case : Failed");
		}
		
	}
	
	@Test(priority = 0)
	public void ChromeTest1() {
		System.setProperty("webddriver.chrome.driver", "C:\\Selenium-Programs\\BootCampMavenIntegrationWithJenkinsDemo\\Chrome Web Drivers\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(ChromeBaseUrl);
		
		String expectedTitle = "Downloads | Selenium";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		System.out.println("Current URL: " + url);
		System.out.println("URL length: " + urlLength);
		
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test Script Passed : Did a Wonderful Job.......!");
		} else {
			System.out.println("Title not matched: Test Script Failed: Mentor Is Bad ");
		}
		
		String actualURL = url;
		String expURL = driver.getCurrentUrl();
		driver.navigate().refresh();
		
		if(actualURL.equals(expURL)) {
			System.out.println("URL matched: Test Script Passed : Did a Wonderful Job......!");
		} else {
			System.out.println("URL not matched: Test Script Failed: Did Job ");
		}
		driver.quit();
	}
	
	
	@Test(priority = 5)
	public void FirefoxTest() {
		System.setProperty("webddriver.chrome.driver", "C:\\Selenium-Programs\\BootCampMavenIntegrationWithJenkinsDemo\\Firefox Web Drivers\\geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(ChromeBaseUrl);
		
		String expectedTitle = "Downloads | Selenium";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		System.out.println("Current URL: " + url);
		System.out.println("URL length: " + urlLength);
		
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test Script Passed : Did a Wonderful Job.......!");
		} else {
			System.out.println("Title not matched: Test Script Failed: Mentor Is Bad ");
		}
		
		
		
		String actualURL = url;
		String expURL = driver.getCurrentUrl();
		driver.navigate().refresh();
		
		if(actualURL.equals(expURL)) {
			System.out.println("URL matched: Test Script Passed : Did a Wonderful Job......!");
		} else {
			System.out.println("URL not matched: Test Script Failed: Did Job ");
		}
		driver.quit();
	}
}
