package edu.tamut.project2.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import edu.tamut.project2.pages.VisitUsPage;

/** Test Case 1: Verify "Visit Us" page from the TAMUT main site. */
public class TestVisitUs extends BaseTest {

	@Test
	public void testVisitUsFromAboutMenu() {
		// Step 2: click "Visit Us" from the "About" menu
		VisitUsPage visitUsPage = mainPage.clickVisitUsFromAboutMenu();

		assertTrue(visitUsPage.isUpcomingEventsDisplayed(), "Upcoming Events link");
		assertTrue(visitUsPage.isScheduleCampusTourDisplayed(), "Schedule a Campus Tour link");
		assertTrue(visitUsPage.isVirtualTourDisplayed(), "Virtual Tour link");
		assertTrue(visitUsPage.getTitle().contains("Visit Us"), "Page title contains Visit Us");
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("All Visit Us page tests completed!");
	}
}
