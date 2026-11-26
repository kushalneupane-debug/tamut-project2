package edu.tamut.project2.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Parent of all page objects: holds the driver, an explicit wait and the
 * helpers that every page uses.
 */
public abstract class BasePage {

	protected final WebDriver driver;
	protected final WebDriverWait wait;

	protected BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}

	public String getTitle() {
		return driver.getTitle();
	}

	/** Waits for the first visible element matching the locator and returns it. */
	protected WebElement firstVisible(By locator) {
		return wait.until(d -> {
			List<WebElement> found = d.findElements(locator);
			for (WebElement element : found) {
				if (element.isDisplayed()) {
					return element;
				}
			}
			return null;
		});
	}

	/** Returns true when a visible link matching the locator shows up on the page. */
	protected boolean isDisplayed(By locator) {
		try {
			return firstVisible(locator) != null;
		} catch (TimeoutException e) {
			return false;
		}
	}

	protected void scrollIntoView(WebElement element) {
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({block: 'center'});", element);
	}

	/** Results from the site search open in a new tab; move the driver to it. */
	protected void switchToNewestWindow() {
		String last = null;
		for (String handle : driver.getWindowHandles()) {
			last = handle;
		}
		driver.switchTo().window(last);
	}
}
