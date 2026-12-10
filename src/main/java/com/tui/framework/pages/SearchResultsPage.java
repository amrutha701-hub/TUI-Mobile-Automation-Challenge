package com.tui.framework.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import com.tui.framework.utils.PlatformLocator;

public class SearchResultsPage extends BasePage {

    private final By allTab =
            PlatformLocator.get(
                    "top_app_bar_all_tab",
                    null
            );

    private final By hotelsTab =
            PlatformLocator.get(
                    "top_app_bar_hotels_tab",
                    null
            );

    private final By holidaysTab =
            PlatformLocator.get(
                    "top_app_bar_holidays_tab",
                    null
            );

    private final By hotelName0 =
            PlatformLocator.get(
                    "content_card_hotel_name_0",
                    null
            );

    private final By hotelName1 =
            PlatformLocator.get(
                    "content_card_hotel_name_1",
                    null
            );

    public boolean isSearchResultsPageDisplayed() {

        return displayed(allTab)
                && displayed(hotelsTab)
                && displayed(holidaysTab);
    }

    public void clickAllTab() {
        tap(allTab);
    }

    public void clickHotelsTab() {
        tap(hotelsTab);
    }

    public void clickHolidaysTab() {
        tap(holidaysTab);
    }

    public boolean areHotelResultsDisplayed() {

        return displayed(hotelName0)
                && displayed(hotelName1);
    }

    public String getFirstResultName() {
        return text(hotelName0);
    }

   public String getSecondResultName() {
    scrollDown();
    return text(hotelName1);
}


}