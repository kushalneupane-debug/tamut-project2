package edu.tamut.project2.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import edu.tamut.project2.pages.MainPage;

/** Opens Chrome on https://tamut.edu before each test and closes it afterwards. */
public class BaseTest {

	protected WebDriver driver;
	protected MainPage mainPage;

	@BeforeMethod
	public void setup() {
		ChromeOptions options = new ChromeOptions();
		// Optional: -Dheadless=true and -DchromeArgs="..." for running without a screen.
		boolean headless = Boolean.getBoolean("headless");
		if (headless) {
			options.addArguments("--headless=new", "--window-size=1920,1080");
		}
		String extraArgs = System.getProperty("chromeArgs", "").trim();
		if (!extraArgs.isEmpty()) {
			options.addArguments(extraArgs.split("\\s+"));
		}
		driver = new ChromeDriver(options);
		if (!headless) {
			driver.manage().window().maximize();
		}
		mainPage = new MainPage(driver);
		mainPage.open();
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
