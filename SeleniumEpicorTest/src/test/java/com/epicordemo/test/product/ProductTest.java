package com.epicordemo.test.product;

import com.epicordemo.base.BaseTest;
import com.epicordemo.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Test
    public void testProductHeadDisplays() {
        ProductPage productPage = loginPage.logInto("standard_user", "secret_sauce");
        Assert.assertTrue(productPage.productHeadDisplayed());
    }

}
