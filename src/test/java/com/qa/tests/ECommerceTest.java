
package com.qa.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.pages.LoginPage;
import com.qa.pages.ProductsPage;
import com.qa.pages.CartPage;

public class ECommerceTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
    }

    @Test
    public void verifyProductAddedToCart() {

        String username = "YOUR_REGISTERED_EMAIL";
        String password = "YOUR_PASSWORD";
        String productName = "ZARA COAT 3";

        // Login
        LoginPage loginPage = new LoginPage(driver);

        loginPage.goTo();

        loginPage.login(username, password);

        // Select product
        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addProductToCart(productName);

        // Open cart
        productsPage.openCart();

        // Validate product
        CartPage cartPage = new CartPage(driver);

        boolean productAvailable =
                cartPage.isProductAvailable(productName);

        Assert.assertTrue(
                productAvailable,
                "Product is not available in cart"
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
