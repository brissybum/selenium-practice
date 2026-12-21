package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PomLoginTest extends BaseTest {

    @Test
    public void validLoginShowsProducts() {
        LoginPage login = new LoginPage(driver); // ← here's the line
        login.loginAs("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(driver);
        Assert.assertEquals(inventory.getTitle(), "Products");
    }

    @Test
    public void lockedOutUserSeesError() {
        LoginPage login = new LoginPage(driver);
        login.loginAs("locked_out_user", "secret_sauce");
        Assert.assertTrue(login.getError().contains("locked out"));
    }

    @Test
    //  verifies cart badge updates after adding an item
    public void addBackpackShowsCartBadge() {
        new LoginPage(driver).loginAs("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(driver);
        inventory.addToCart("Sauce Labs Backpack");
        Assert.assertEquals(inventory.getCartCount(), "1");
    }
}
