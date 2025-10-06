package testRunner;

import initial.LoginDataSet;
import initial.Setup;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.LogoutPage;

public class LoginTestRunnerCSV extends Setup {
    @Test (dataProvider = "LoginDataSet", dataProviderClass = LoginDataSet.class)
    public void dologin(String email,String password){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.doLogin(email, password);

        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.doLogout();

    }
}
