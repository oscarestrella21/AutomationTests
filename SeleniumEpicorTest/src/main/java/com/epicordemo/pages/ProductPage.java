package com.epicordemo.pages;

import org.openqa.selenium.By;

public class ProductPage extends BasePage {

    private By productHead = By.xpath("//span[@class='title']");

    public boolean productHeadDisplayed() {
        return find(productHead).isDisplayed();
    }

}

