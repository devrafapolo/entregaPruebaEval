package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {

    private WebDriver driver;

    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueBtn = By.id("continue");
    private By finishBtn = By.id("finish");
    private By successMessage = By.className("complete-header");

    public CheckoutPage(WebDriver driver){
        this.driver = driver;
    }

    private By overviewTitle = By.className("title");

    public void waitForOverviewPage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.textToBe(overviewTitle, "Checkout: Overview"));
    }

    public void fillCheckoutInfo(String name, String lastNameTxt
    , String zip){
        driver.findElement(firstName).sendKeys(name);
        driver.findElement(lastName).sendKeys(lastNameTxt);
        driver.findElement(postalCode).sendKeys(zip);
        driver.findElement(continueBtn).click();
    }

    public void finishPurchase(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(finishBtn)).click();
        //driver.findElement(finishBtn).click(); se usa esperas explícitas hasta que el btn aparezca
    }

    public String getConfirmationMessage(){
        return driver.findElement(successMessage).getText();
    }
}
