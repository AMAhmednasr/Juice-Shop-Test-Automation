package com.juiceshop.tests;

import com.juiceshop.drivers.GUIDriver;
import com.juiceshop.drivers.WebDriverProvider;
import com.juiceshop.listeners.TestNGListeners;
import com.juiceshop.utils.dataReader.JsonReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;


@Listeners(TestNGListeners.class)
public class BaseTest  implements WebDriverProvider {
    protected GUIDriver driver;
    protected JsonReader testData;



    @Override
    public WebDriver getWebDriver() {
        return driver.quitDriver();
    }
}
