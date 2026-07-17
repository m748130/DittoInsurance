package tests;

import base.BaseTest;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MMTHotelPage;
import java.util.List;

public class MMTHotelTest extends BaseTest {

    @Test
    public void testGetMumbaiHotelsForToday() {
        MMTHotelPage hotelPage = new MMTHotelPage(driver);
        
        testLog.log(Status.INFO, "Navigating to MakeMyTrip homepage.");
        hotelPage.openSite();
        
        testLog.log(Status.INFO, "Clicking onto the Hotel search module.");
        hotelPage.navigateToHotels();
        
        testLog.log(Status.INFO, "Configuring location inputs for: Mumbai.");
        hotelPage.selectCity("Mumbai");
        
        testLog.log(Status.INFO, "Selecting current system calendar date placeholder.");
        hotelPage.selectCurrentDate();
        
        testLog.log(Status.INFO, "Submitting search parameters grid form.");
        hotelPage.clickSearch();

        testLog.log(Status.INFO, "Scrolling to pull dynamic lazy-load hotel listings.");
        List<String> hotels = hotelPage.getAllHotelNames();
        
        System.out.println("\n--- Found " + hotels.size() + " Hotels in Mumbai for Today ---");
        for (int i = 0; i < hotels.size(); i++) {
            System.out.println((i + 1) + ". " + hotels.get(i));
        }

        testLog.log(Status.INFO, "Validating total results found count.");
        Assert.assertTrue(hotels.size() > 0, "Hotel extraction array returned zero items.");
    }
}
