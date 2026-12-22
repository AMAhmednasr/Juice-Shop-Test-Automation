
package com.juiceshop.pages.components;

import com.juiceshop.drivers.GUIDriver;
import org.openqa.selenium.By;

public class WelcomeComponent {

    private final GUIDriver driver;

    public WelcomeComponent(GUIDriver driver) {
        this.driver = driver;
    }

    // Locators
    private final By dismissWelcomeButton =
            By.xpath("//button[contains(.,'Dismiss')]");

    private final By acceptCookiesButton =
            By.xpath("//a[contains(.,'Me want it!')]");

    // Actions
    public WelcomeComponent dismissWelcomeBanner() {
        driver.element().click(dismissWelcomeButton);
        return this;
    }

    public WelcomeComponent acceptCookieNotice() {
        driver.element().click(acceptCookiesButton);
        return this;
    }

    public WelcomeComponent dismissAll() {
        dismissWelcomeBanner();
        acceptCookieNotice();
        return this;
    }
}
