
package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Verify whether the product exists in the cart
    public boolean isProductAvailable(String productName) {

        return driver.findElements(
            By.xpath("//h3[text()='" + productName + "']")
        ).size() > 0;
    }
}
