package edu.tamut.project2.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import edu.tamut.project2.pages.ComputerSciencePage;
import edu.tamut.project2.pages.SearchResultsPage;
import edu.tamut.project2.pages.VisitUsPage;

/** Test Case 2: Verify "Computer Science" department appears first in TAMUT search. */
public class TestSearchComputerScience extends BaseTest {

	@Test
	public void testComputerScienceFromSearch() {
		// Step 2: search for "Computer Science"
		SearchResultsPage resultsPage = mainPage.search("Computer Science");
		assertTrue(resultsPage.isResultLinkDisplayed("Computer Science"), "Computer Science result link");

		// Step 3: click the first link which contains "Computer Science"
		ComputerSciencePage csPage = resultsPage.clickFirstComputerScienceResult();
		assertTrue(csPage.isAccreditationDisplayed(), "Accreditation link");
		assertTrue(csPage.isFacultyDisplayed(), "Faculty link");
		assertTrue(csPage.isApplyDisplayed(), "Apply link");
		assertTrue(csPage.isVisitUsDisplayed(), "Visit Us link");

		// Step 4: click "Visit Us"
		VisitUsPage visitUsPage = csPage.clickVisitUs();
		assertTrue(visitUsPage.isUpcomingEventsDisplayed(), "Upcoming Events link");
		assertTrue(visitUsPage.isScheduleCampusTourDisplayed(), "Schedule a Campus Tour link");
		assertTrue(visitUsPage.isVirtualTourDisplayed(), "Virtual Tour link");
		assertTrue(visitUsPage.getTitle().contains("Visit Us"), "Page title contains Visit Us");
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("All Computer Science search tests completed!");
	}
}
