package com.automation.base;

import com.automation.factory.DriverFactory;
import com.automation.utils.AllureListener;
import org.openqa.selenium.WebDriver;
import com.automation.utils.ConfigReader;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        //driver.get("https://www.saucedemo.com/");
        driver.get(ConfigReader.get("base.url"));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if(ITestResult.FAILURE == result.getStatus()){
            AllureListener.saveScreenshot(driver);
        }
        DriverFactory.quitDriver();
    }
}
