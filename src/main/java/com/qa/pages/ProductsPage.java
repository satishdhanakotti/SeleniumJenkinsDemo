
package com.qa.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductsPage {

    WebDriver driver;

    By products = By.cssSelector(".card-body");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addProductToCart(String productName) {

        List<WebElement> productList =
                driver.findElements(products);

        for (WebElement product : productList) {

            String name = product.findElement(
                By.tagName("b")
            ).getText();

            if (name.equalsIgnoreCase(productName)) {

                product.findElement(
                    By.xpath(".//button[contains(text(),'Add To Cart')]")
                ).click();

                break;
            }
        }
    }

    public void openCart() {

        driver.findElement(
            By.cssSelector("[routerlink*='cart']")
        ).click();
    }
}
