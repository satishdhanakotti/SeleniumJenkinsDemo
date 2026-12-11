
package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    By email = By.id("userEmail");
    By password = By.id("userPassword");
    By loginButton = By.id("login");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goTo() {
        driver.get("https://rahulshettyacademy.com/client/");
    }

    public void login(String username, String pwd) {

        driver.findElement(email).sendKeys(username);

        driver.findElement(password).sendKeys(pwd);

        driver.findElement(loginButton).click();
    }
}
