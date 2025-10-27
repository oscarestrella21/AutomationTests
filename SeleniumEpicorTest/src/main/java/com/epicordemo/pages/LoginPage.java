package com.epicordemo.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private By userField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");

    //Uses set method from BasePage to set the username in the username field
    public void setUserField(String username) {
        set(userField, username);
    }

    public void setPasswordField(String password) {
        set(passwordField, password);
    }

    //Transition method as the page transitions from login to products page
    public ProductPage clickLogin() {
        click(loginButton);
        return new ProductPage();
    }

    public ProductPage logInto(String username, String password) {
        setUserField(username);
        setPasswordField(password);
        return clickLogin();
    }

}


