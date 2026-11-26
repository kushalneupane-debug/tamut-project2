package edu.tamut.project2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Visit Us page: https://tamut.edu/visit/index.html */
public class VisitUsPage extends BasePage {

	private final By upcomingEventsLink = By.linkText("Upcoming Events");
	private final By scheduleCampusTourLink = By.linkText("Schedule a Campus Tour");
	private final By virtualTourLink = By.linkText("Virtual Tour");

	public VisitUsPage(WebDriver driver) {
		super(driver);
		wait.until(d -> d.getTitle().contains("Visit Us"));
	}

	public boolean isUpcomingEventsDisplayed() {
		return isDisplayed(upcomingEventsLink);
	}

	public boolean isScheduleCampusTourDisplayed() {
		return isDisplayed(scheduleCampusTourLink);
	}

	public boolean isVirtualTourDisplayed() {
		return isDisplayed(virtualTourLink);
	}
}
