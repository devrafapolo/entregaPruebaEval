package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class InventoryPage {
    private WebDriver driver;

    private By firstProductAddBtn = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver){
        this.driver = driver;
    }

    public void addFirstProductToCart(){
        driver.findElement(firstProductAddBtn).click();
    }

    public void goToCart(){
        driver.findElement(cartIcon).click();
    }
}
