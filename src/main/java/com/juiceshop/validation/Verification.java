package com.juiceshop.validation;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Verification extends BaseAssertion {


    public Verification() {
        super();
    }
    public Verification(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
    }

    @Override
    protected void assertEquals(Object actual, Object expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }

    @Step("Verify expected boolean equals actual boolean")
    public void Equals(boolean actual, boolean expected, String message) {

        Assert.assertEquals(actual, expected, message);
    }

    public void Equals(int actualQuantity, int expectedQuantity) {
        Assert.assertEquals(actualQuantity, expectedQuantity, "Product quantity does not match");
    }

    public void Equals(int i, int i1, String basketTotalCalculationIsIncorrect)
    {
        Assert.assertEquals(i, i1, basketTotalCalculationIsIncorrect);
    }

    // Hard assertion - if fails, test stops execution

}
