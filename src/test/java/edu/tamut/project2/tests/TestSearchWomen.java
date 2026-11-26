package edu.tamut.project2.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import edu.tamut.project2.pages.SearchResultsPage;
import edu.tamut.project2.pages.WomenForTamutPage;

/** Test Case 4: Verify "Women for A&M-Texarkana" page is shown first in TAMUT search. */
public class TestSearchWomen extends BaseTest {

	@Test
	public void testWomenForTamutFromSearch() {
		// Step 2: search for "Women"
		SearchResultsPage resultsPage = mainPage.search("Women");
		assertTrue(resultsPage.isResultLinkDisplayed("Women for A&M"), "Women for A&M result link");
		assertTrue(resultsPage.getFirstResultHref("Women for A&M").contains("tamut"), "Women result points to tamut");

		// Step 3: click the first link which contains "Women"
		WomenForTamutPage womenPage = resultsPage.clickFirstWomenResult();
		assertTrue(womenPage.isMakeScholarshipDonationDisplayed(), "Make a Scholarship Donation link");
		assertTrue(womenPage.isJoinWomenDisplayed(), "Join Women for A&M-Texarkana link");
		assertTrue(womenPage.titleIncludesWomenForTamut(), "Title includes Women for A&M-Texarkana");
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("All Women TAMUT search tests completed!");
	}
}
