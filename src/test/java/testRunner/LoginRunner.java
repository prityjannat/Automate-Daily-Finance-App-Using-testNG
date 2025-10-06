package testRunner;

import initial.Setup;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.LogoutPage;

public class LoginRunner extends Setup {
    @Test(priority = 1,description = "Admin can login successfully")
    public void login() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.doLogin("admin@test.com","admin123");
        String actualResult = driver.findElement(By.tagName("h2")).getText();
        String expectedResult = "Admin Dashboard";
        Assert.assertEquals(actualResult,expectedResult);
    }
    @Test(priority = 2, description = "Logout Successfully ")
    public void logout(){
        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.doLogout();
    }

}
