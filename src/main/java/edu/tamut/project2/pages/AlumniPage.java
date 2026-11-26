package edu.tamut.project2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Alumni and Friends page: https://tamut.edu/alumni/index.html */
public class AlumniPage extends BasePage {

	private final By orderAlumniBrickLink = By.linkText("Order Alumni Brick");
	private final By alumniAssociationLink = By.partialLinkText("Alumni Association");
	private final By updateAlumniInformationLink = By.linkText("Update Alumni Information");
	private final By womenForTamutLink = By.partialLinkText("Women for A&M");

	public AlumniPage(WebDriver driver) {
		super(driver);
		wait.until(d -> d.getTitle().contains("Alumni"));
	}

	public boolean isOrderAlumniBrickDisplayed() {
		return isDisplayed(orderAlumniBrickLink);
	}

	public boolean isAlumniAssociationDisplayed() {
		return isDisplayed(alumniAssociationLink);
	}

	public boolean isUpdateAlumniInformationDisplayed() {
		return isDisplayed(updateAlumniInformationLink);
	}

	public boolean isWomenForTamutDisplayed() {
		return isDisplayed(womenForTamutLink);
	}

	public WomenForTamutPage clickWomenForTamut() {
		WebElement link = firstVisible(womenForTamutLink);
		scrollIntoView(link);
		link.click();
		return new WomenForTamutPage(driver);
	}
}
